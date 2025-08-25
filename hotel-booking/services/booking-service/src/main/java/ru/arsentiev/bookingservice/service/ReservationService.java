package ru.arsentiev.bookingservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.arsentiev.bookingservice.dto.ReservationResponseDto;
import ru.arsentiev.bookingservice.mapper.ReservationResponseMapper;
import ru.arsentiev.bookingservice.model.Reservation;
import ru.arsentiev.bookingservice.repository.ReservationRepository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Сервис для получения информации о бронированиях.
 * Предоставляет методы для получения брони по ID и списка броней пользователя.
 */
@Service
@RequiredArgsConstructor
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final ReservationResponseMapper responseMapper;

    /**
     * Получить бронирование по его идентификатору.
     *
     * @param id идентификатор бронирования
     * @return DTO бронирования
     * @throws IllegalArgumentException если бронь не найдена
     */
    public ReservationResponseDto getById(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Бронирование с ID " + id + " не найдено"));
        return responseMapper.toDto(reservation);
    }

    /**
     * Получить все бронирования для заданного пользователя.
     *
     * @param userId идентификатор пользователя
     * @return список DTO броней
     */
    public List<ReservationResponseDto> getByUser(UUID userId) {
        List<Reservation> list = reservationRepository.findAllByUserId(userId);
        return list.stream()
                .map(responseMapper::toDto)
                .collect(Collectors.toList());
    }
}
