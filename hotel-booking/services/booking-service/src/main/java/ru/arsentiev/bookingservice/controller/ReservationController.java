package ru.arsentiev.bookingservice.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.arsentiev.bookingservice.dto.ReservationCancelRequestDto;
import ru.arsentiev.bookingservice.dto.ReservationRequestDto;
import ru.arsentiev.bookingservice.dto.ReservationResponseDto;
import ru.arsentiev.bookingservice.service.BookingCancellationService;
import ru.arsentiev.bookingservice.service.BookingService;
import ru.arsentiev.bookingservice.service.ReservationService;
import ru.arsentiev.bookingservice.service.RoomAssignmentService;

import java.util.List;
import java.util.UUID;

/**
 * REST-контроллер для операций с бронированиями.
 */
@RestController
@RequestMapping("/api/booking")
@RequiredArgsConstructor
public class ReservationController {

    private final BookingService bookingService;
    private final ReservationService reservationService;
    private final BookingCancellationService cancellationService;

    private final RoomAssignmentService assignmentService;

    @GetMapping("/{reservationId}/rooms")
    @ResponseStatus(HttpStatus.OK)
    public List<String> getRooms(@PathVariable Long reservationId) {
        return assignmentService.getAssignedRoomNumbers(reservationId);
    }

    /**
     * Создание нового бронирования.
     *
     * @param requestDto DTO с параметрами бронирования
     * @return DTO созданного бронирования
     * @throws JsonProcessingException при ошибке сериализации события
     */
    @PostMapping("/book")
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationResponseDto create(@RequestBody ReservationRequestDto requestDto) throws JsonProcessingException {
        return bookingService.book(requestDto);
    }

    /**
     * Отмена существующего бронирования.
     *
     * @param cancelDto DTO с данными для отмены (reservationId, userId)
     * @throws JsonProcessingException при ошибке сериализации события
     */
    @PostMapping("/cancel")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancel(@RequestBody ReservationCancelRequestDto cancelDto) throws JsonProcessingException {
        cancellationService.cancelReservation(cancelDto);
    }

    /**
     * Получение бронирования по идентификатору.
     *
     * @param reservationId ID бронирования
     * @return DTO бронирования
     */
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ReservationResponseDto getById(@PathVariable("id") Long reservationId) {
        return reservationService.getById(reservationId);
    }

    /**
     * Получение списка бронирований пользователя.
     *
     * @param userId ID пользователя
     * @return список DTO бронирований
     */
    @GetMapping("/user/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public List<ReservationResponseDto> getByUser(@PathVariable("userId") UUID userId) {
        return reservationService.getByUser(userId);
    }
}