package ru.arsentiev.hotelservice.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.arsentiev.dto.RoomTypeAvailabilityEvent;
import ru.arsentiev.hotelservice.model.ProcessedEvent;
import ru.arsentiev.hotelservice.repository.ProcessedEventRepository;
import ru.arsentiev.hotelservice.repository.RoomTypeAvailabilityRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class RoomTypeAvailabilityService {
    private final RoomTypeAvailabilityRepository repository;
    private final ProcessedEventRepository processedEventRepository;


    @Transactional
    public void updateAvailability(RoomTypeAvailabilityEvent event) {
        log.info("Received RoomTypeAvailabilityEvent: id={}, roomTypeId={}, date={}, availableRooms={}",
                event.getId(), event.getRoomTypeId(), event.getDate(), event.getAvailableRooms());

        if (processedEventRepository.existsById(event.getId())) {
            log.warn("Event {} уже обработан ранее, пропускаем", event.getId());
            return;
        }

        Long roomTypeId = event.getRoomTypeId();
        LocalDate date = event.getDate();
        int available = event.getAvailableRooms();
        log.debug("Пытаемся обновить availability: roomTypeId={}, date={}, available={}",
                roomTypeId, date, available);

        int updated = repository.updateAvailable(roomTypeId, date, available);
        log.debug("Результат обновления rowsUpdated={}", updated);
        if (updated == 0) {
            log.error("Не найдено записи room_type_availability для roomTypeId={} и date={}", roomTypeId, date);
            throw new EntityNotFoundException(
                    String.format("RoomTypeAvailability not found for roomTypeId=%d and date=%s", roomTypeId, date)
            );
        }

        ProcessedEvent processed = ProcessedEvent.builder()
                .eventId(event.getId())
                .processedAt(OffsetDateTime.now())
                .build();
        processedEventRepository.save(processed);
        log.info("Event {} успешно обработан и сохранён в processed_events", event.getId());
    }

}
