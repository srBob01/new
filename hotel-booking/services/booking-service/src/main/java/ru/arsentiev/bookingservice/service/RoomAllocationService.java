package ru.arsentiev.bookingservice.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.arsentiev.bookingservice.model.Reservation;
import ru.arsentiev.bookingservice.model.RoomAssignment;
import ru.arsentiev.bookingservice.repository.ReservationRepository;
import ru.arsentiev.bookingservice.repository.RoomAssignmentRepository;
import ru.arsentiev.bookingservice.repository.RoomRepository;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class RoomAllocationService {
    private final RoomAssignmentRepository assignmentRepo;
    private final RoomRepository roomRepo;
    private final ReservationRepository reservationRepo;

    /**
     * Ежедневно в 12:01:
     * 1) Выселение — удаляем assignments для окончившихся резов
     * 2) Заезд — назначаем свободные номера новым резам
     */
    @Transactional
    public void allocateForDate(LocalDate today) {
        // Шаг 1: Освобождение номеров - удаление назначений для завершившихся бронирований
        // (где дата выезда == сегодняшней дате)
        assignmentRepo.deleteByExpiredReservations(today);
        // Шаг 2: Получение списка бронирований, которые начинаются сегодня
        // (дата заезда == сегодняшней дате)
        List<Reservation> arrivals = reservationRepo.findArrivals(today);
        // Обработка каждого бронирования из списка arrivals
        for (Reservation r : arrivals) {
            // Шаг 3.1: Получение параметров бронирования
            int count = r.getCountRooms(); // сколько номеров нужно
            Long type = r.getRoomTypeId(); // тип номера
            // Шаг 3.2: Поиск свободных номеров нужного типа в нужном количестве
            List<String> freeNums = roomRepo.findFreeRoomNumbers(type, count);
            // Шаг 3.3: Назначение найденных номеров текущему бронированию
            for (int i = 0; i < freeNums.size(); i++) {
                // Шаг 3.4: Создание объекта назначения номера
                RoomAssignment ra = RoomAssignment.builder()
                        .roomTypeId(type)
                        .roomNumber(freeNums.get(i))
                        .reservationId(r.getId())
                        .indexInReservation(i + 1) // порядковый номер в рамках брони
                        .build();

                // Шаг 3.5: Сохранение назначения в базу данных
                assignmentRepo.save(ra);
            }
        }
    }

    @Transactional
    public void allocateForToday() {
        allocateForDate(LocalDate.now());
    }
}

