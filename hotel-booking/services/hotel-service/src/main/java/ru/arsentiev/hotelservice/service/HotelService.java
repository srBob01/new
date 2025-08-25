package ru.arsentiev.hotelservice.service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import ru.arsentiev.hotelservice.dto.*;
import ru.arsentiev.hotelservice.mapper.HotelMapper;
import ru.arsentiev.hotelservice.model.Hotel;
import ru.arsentiev.hotelservice.repository.HotelRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class HotelService {
    private final HotelRepository repo;
    private final HotelMapper mapper;

    public Slice<HotelShortDto> filter(@Valid HotelFilter filter, int page, int size) {
        log.debug("Filtering hotels with {} (page={}, size={})", filter, page, size);
        Pageable pg = PageRequest.of(page, size);
        Slice<Hotel> slice = repo.findByFilter(filter, pg);
        Slice<HotelShortDto> result = slice.map(mapper::toShortDto);
        log.debug("Found {} hotels (hasNext={})", result.getContent().size(), result.hasNext());
        return result;
    }

    public HotelShortDto getShortById(Long id) {
        log.debug("Loading short view of Hotel id={}", id);
        Hotel h = repo.findWithDetailsById(id)
                .orElseThrow(() -> {
                    log.warn("Hotel with id={} not found", id);
                    return new ResourceNotFoundException("Hotel with id " + id + " not found");
                });
        HotelShortDto dto = mapper.toShortDto(h);
        log.debug("Loaded HotelShortDto: {}", dto);
        return dto;
    }

    public HotelBigDto getBigById(Long id) {
        log.debug("Loading full view of Hotel id={}", id);
        Hotel h = repo.findWithDetailsById(id)
                .orElseThrow(() -> {
                    log.warn("Hotel with id={} not found", id);
                    return new ResourceNotFoundException("Hotel with id " + id + " not found");
                });
        HotelBigDto dto = mapper.toBigDto(h);
        log.debug("Loaded HotelBigDto: {}", dto);
        return dto;
    }
}