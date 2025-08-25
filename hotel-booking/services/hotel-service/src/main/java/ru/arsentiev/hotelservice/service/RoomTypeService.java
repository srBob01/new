package ru.arsentiev.hotelservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import ru.arsentiev.hotelservice.dto.*;
import ru.arsentiev.hotelservice.mapper.RoomFilterMapper;
import ru.arsentiev.hotelservice.mapper.RoomTypeMapper;
import ru.arsentiev.hotelservice.model.RoomType;
import ru.arsentiev.hotelservice.repository.RoomTypeRepository;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RoomTypeService {
    private final RoomTypeRepository repo;
    private final RoomTypeMapper mapper;
    private final RoomFilterMapper roomFilterMapper;

    public Slice<RoomTypeShortDto> filter(
            RoomFilter filter, List<Long> amenityIds, List<Long> bedTypeIds,
            int page, int size) {
        LocalDate checkIn = filter.getCheckIn();
        LocalDate checkOut = filter.getCheckOut();

        log.debug("Filtering RoomTypes with {} (page={}, size={})", filter, page, size);

        if (checkIn == null || checkOut == null) {
            log.warn("Missing checkIn/checkOut: checkIn={}, checkOut={}", checkIn, checkOut);
            throw new IllegalArgumentException("Both checkIn and checkOut dates must be provided");
        }
        if (!checkIn.isBefore(checkOut)) {
            log.warn("Invalid date range: checkIn={}, checkOut={}", checkIn, checkOut);
            throw new IllegalArgumentException("checkIn must be before checkOut");
        }

        long days = ChronoUnit.DAYS.between(checkIn, checkOut);
        Pageable pg = PageRequest.of(page, size);
        RoomFilterWithList rf = roomFilterMapper.toFiler(filter, amenityIds, bedTypeIds);
        Slice<RoomType> slice = repo.findByFilter(rf, pg);
        Slice<RoomTypeShortDto> result = slice.map(rt -> mapper.toShortDto(rt, days, filter.getCountRooms()));

        log.debug("Found {} room types (hasNext={})", result.getContent().size(), result.hasNext());
        return result;
    }

    public RoomTypeBigDto getById(Long roomTypeId) {
        log.debug("Loading RoomType id={} for preview", roomTypeId);
        RoomType rt = repo.findWithDetailsById(roomTypeId)
                .orElseThrow(() -> {
                    log.warn("RoomType id={} not found", roomTypeId);
                    return new ResourceNotFoundException("RoomType with id " + roomTypeId + " not found");
                });
        log.debug("Loading RoomType id={} for preview", roomTypeId);
        RoomTypeBigDto dto = mapper.toBigDto(rt, 1, 1);
        log.debug("Loaded RoomTypeBigDto: {}", dto);
        return dto;
    }

    public RoomTypeBigDto getById(Long roomTypeId, LocalDate checkIn, LocalDate checkOut, Integer countRooms) {
        log.debug("Loading RoomType id={} for booking from {} to {}", roomTypeId, checkIn, checkOut);

        if (checkIn == null || checkOut == null) {
            log.warn("Missing checkIn/checkOut for booking: checkIn={}, checkOut={}", checkIn, checkOut);
            throw new IllegalArgumentException("Both checkIn and checkOut dates must be provided");
        }
        if (!checkIn.isBefore(checkOut)) {
            log.warn("Invalid booking date range: checkIn={}, checkOut={}", checkIn, checkOut);
            throw new IllegalArgumentException("checkIn must be before checkOut");
        }

        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        LocalDate end = checkOut.minusDays(1);

        long cnt = repo.countAvailableDays(roomTypeId, checkIn, end, countRooms);
        if (cnt != nights) {
            log.warn("RoomType {} not available for dates {}–{}: only {} days free, but {} needed",
                    roomTypeId, checkIn, checkOut, cnt, nights);
            throw new ResourceNotFoundException("RoomType " + roomTypeId + " is not available for the entire period");
        }

        RoomType rt = repo.findWithDetailsById(roomTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("RoomType " + roomTypeId + " not found"));

        return mapper.toBigDto(rt, nights, countRooms);
    }

    public List<RoomTypeShortDto> findAllByHotel(Long hotelId) {
        log.debug("Loading all RoomTypes for Hotel id={}", hotelId);
        List<RoomType> list = repo.findAllByHotelIdWithDetails(hotelId);
        return list.stream()
                .map(rt -> mapper.toShortDto(rt, 1, 1))
                .toList();
    }
}