package ru.arsentiev.hotelservice.repository.impl;

import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;
import org.springframework.stereotype.Repository;
import ru.arsentiev.hotelservice.dto.RoomFilterWithList;
import ru.arsentiev.hotelservice.model.*;
import ru.arsentiev.hotelservice.repository.RoomTypeRepositoryCustom;
import ru.arsentiev.hotelservice.repository.filter.RoomFilterStep;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Реализация кастомного репозитория для поиска и получения сущностей RoomType по фильтрам с
 * поддержкой пагинации и сортировки.
 */
@Repository
@RequiredArgsConstructor
public class RoomTypeRepositoryImpl implements RoomTypeRepositoryCustom {
    private final JPAQueryFactory query;
    private final QRoomType rt = QRoomType.roomType;
    private final QHotel h = QHotel.hotel;
    private final QCity c = QCity.city;
    private final QRoomTypePhoto photo = QRoomTypePhoto.roomTypePhoto;
    private final List<RoomFilterStep> steps;

    /**
     * Поиск RoomType по заданным фильтрам с поддержкой пагинации и сортировки.
     *
     * @param rf       DTO с фильтрами и списочными параметрами
     * @param pageable информация о странице (номер, размер, сортировка)
     * @return срез (Slice) найденных сущностей RoomType
     */
    @Override
    public Slice<RoomType> findByFilter(RoomFilterWithList rf, Pageable pageable) {
        // Шаг 1. Получаем список ID комнат, удовлетворяющих всем фильтрам
        List<Long> filteredIds = buildFilteredIds(rf);
        // Шаг 2. Получаем ID для текущей страницы с учетом пагинации и сортировки
        List<Long> pageIds = fetchPageIds(filteredIds, rf, pageable);
        // Шаг 3. Проверяем, есть ли следующая страница (берем на 1 элемент больше)
        boolean hasNext = pageIds.size() > pageable.getPageSize();
        // Шаг 4. Если следующая страница есть, удаляем лишний элемент
        if (hasNext) {
            pageIds.removeLast();
        }
        // Шаг 5. Загружаем полные данные RoomType по полученным ID (без порядка)
        List<RoomType> itemsUnordered = fetchRoomTypesByIds(pageIds);
        // Шаг 6. Восстанавливаем порядок RoomType согласно порядку ID
        List<RoomType> itemsOrdered = orderRoomTypesByIds(itemsUnordered, pageIds);
        // Шаг 7. Возвращаем результат в виде Slice с информацией о пагинации
        return new SliceImpl<>(itemsOrdered, pageable, hasNext);
    }

    /**
     * Собирает пересечение всех списков id, полученных от шагов фильтрации.
     *
     * @param rf фильтры
     * @return список id, удовлетворяющих всем условиям
     */
    private List<Long> buildFilteredIds(RoomFilterWithList rf) {
        // Шаг 1. Для каждого фильтрующего шага проверяем применимость и получаем список ID
        List<List<Long>> lists = steps.stream()
                // Фильтруем только применимые шаги
                .filter(step -> step.applicable(rf))
                // Применяем каждый шаг и получаем список ID
                .map(step -> step.apply(rf))
                .toList();
        // Шаг 2. Если нет ни одного подходящего элемента- возвращаем пустой список
        if (lists.isEmpty()) {
            return Collections.emptyList();
        }
        // Шаг 3. Начинаем с первого списка ID как базового множества
        Set<Long> resultIds = new HashSet<>(lists.getFirst());
        // Шаг 4. Последовательно находим пересечение со всеми остальными списками
        for (int i = 1; i < lists.size(); i++) {
            resultIds.retainAll(lists.get(i));  // Оставляем только общие элементы
            if (resultIds.isEmpty()) {
                break;  // Если пересечение пустое, дальше можно не проверять
            }
        }
        // Шаг 5. Возвращаем результат в виде списка
        return new ArrayList<>(resultIds);
    }

    /**
     * Получает страницу id сущностей после применения сортировки и пагинации.
     *
     * @param ids      список id для выборки
     * @param rf       параметры сортировки
     * @param pageable параметры пагинации
     * @return список id на текущую страницу (с запасом на проверку hasNext)
     */
    private List<Long> fetchPageIds(List<Long> ids, RoomFilterWithList rf, Pageable pageable) {
        if (ids.isEmpty()) {
            return Collections.emptyList();
        }

        JPAQuery<Long> idQuery = query.select(rt.id)
                .from(rt)
                .join(rt.hotel, h)
                .where(rt.id.in(ids));

        applySorting(idQuery, rf);

        return idQuery
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize() + 1)
                .fetch();
    }

    /**
     * Применяет сортировку к запросу idQuery на основе типа сортировки из фильтра.
     *
     * @param idQuery запрос для выборки id
     * @param rf      параметры сортировки
     */
    private void applySorting(JPAQuery<Long> idQuery, RoomFilterWithList rf) {
        if (rf.getRoomSortType() != null) {
            switch (rf.getRoomSortType()) {
                case DISTANCE_ASC -> idQuery.orderBy(h.distanceToCenterMeters.asc());
                case PRICE_ASC -> idQuery.orderBy(rt.price.asc());
                case PRICE_DESC -> idQuery.orderBy(rt.price.desc());
            }
        } else {
            idQuery.orderBy(rt.id.asc());
        }
    }

    /**
     * Загружает сущности RoomType по списку id вместе с необходимыми fetchJoin.
     *
     * @param ids список id
     * @return список загруженных RoomType без учёта порядка
     */
    private List<RoomType> fetchRoomTypesByIds(List<Long> ids) {
        if (ids.isEmpty()) {
            return Collections.emptyList();
        }

        return query.select(rt).distinct()
                .from(rt)
                .join(rt.hotel, h).fetchJoin()
                .join(h.city, c).fetchJoin()
                .leftJoin(rt.photos, photo).fetchJoin()
                .where(rt.id.in(ids))
                .fetch();
    }

    /**
     * Упорядочивает загруженные RoomType в том порядке, в котором заданы ids.
     *
     * @param items список загруженных сущностей (без порядка)
     * @param ids   исходный порядок id
     * @return упорядоченный список RoomType
     */
    private List<RoomType> orderRoomTypesByIds(List<RoomType> items, List<Long> ids) {
        Map<Long, RoomType> map = items.stream()
                .collect(Collectors.toMap(RoomType::getId, Function.identity()));

        return ids.stream()
                .map(map::get)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }
}
