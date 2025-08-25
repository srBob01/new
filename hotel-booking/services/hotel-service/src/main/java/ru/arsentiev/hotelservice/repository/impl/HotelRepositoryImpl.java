package ru.arsentiev.hotelservice.repository.impl;

import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Repository;
import ru.arsentiev.hotelservice.dto.HotelFilter;
import ru.arsentiev.hotelservice.model.*;
import ru.arsentiev.hotelservice.predicate.QPredicates;
import ru.arsentiev.hotelservice.repository.HotelRepositoryCustom;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class HotelRepositoryImpl implements HotelRepositoryCustom {
    private final JPAQueryFactory query;
    private final QHotel h = QHotel.hotel;
    private final QCity c = QCity.city;

    @Override
    public Slice<Hotel> findByFilter(HotelFilter f, Pageable pageable) {
        // 1. собираем простые условия
        Predicate p = getPredicate(f);
        // 2. базовый запрос
        var base = query.selectFrom(h)
                .join(h.city, c).fetchJoin()
                .where(p);
        // 3. сортировка
        if (f.getHotelSortType() != null) {
            switch (f.getHotelSortType()) {
                case DISTANCE_ASC -> base.orderBy(h.distanceToCenterMeters.asc());
                case STARS_DESC -> base.orderBy(h.stars.desc());
            }
        }
        // 4. пагинация через Slice (fetch +1)
        List<Hotel> items = base
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize() + 1)
                .fetch();

        boolean hasNext = items.size() > pageable.getPageSize();
        if (hasNext) {
            items.removeLast();
        }
        return new SliceImpl<>(items, pageable, hasNext);
    }

    private Predicate getPredicate(HotelFilter f) {
        return QPredicates.builder()
                .add(f.getCityName(), c.name::containsIgnoreCase)
                .add(f.getHotelName(), h.name::containsIgnoreCase)
                .add(f.getStarsMin(), h.stars::goe)
                .add(f.getPaymentTypeId(), h.paymentType.id::eq)
                .add(f.getBookingTypeId(), h.bookingType.id::eq)
                .buildAnd();
    }
}
