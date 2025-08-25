package ru.arsentiev.bookingservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.arsentiev.bookingservice.model.RoomAssignment;
import ru.arsentiev.bookingservice.repository.RoomAssignmentRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomAssignmentService {
    private final RoomAssignmentRepository assignmentRepo;

    /**
     * Возвращает список номеров, назначенных для указанного бронирования,
     * в порядке indexInReservation.
     *
     * @param reservationId ID бронирования
     */
    public List<String> getAssignedRoomNumbers(Long reservationId) {
        return assignmentRepo
                .findRoomAssignmentByReservationIdOrderByIndexInReservation(reservationId)
                .stream()
                .map(RoomAssignment::getRoomNumber)
                .toList();
    }
}
