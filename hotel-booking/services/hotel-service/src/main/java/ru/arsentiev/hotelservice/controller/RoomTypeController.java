package ru.arsentiev.hotelservice.controller;

import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Slice;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.arsentiev.hotelservice.dto.RoomFilter;
import ru.arsentiev.hotelservice.dto.RoomTypeBigDto;
import ru.arsentiev.hotelservice.dto.RoomTypeShortDto;
import ru.arsentiev.hotelservice.service.RoomTypeService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/room-types")
@Validated
@RequiredArgsConstructor
public class RoomTypeController {
    private final RoomTypeService service;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Slice<RoomTypeShortDto> filter(
            RoomFilter filter,
            @RequestParam(required = false) List<Long> amenityIds,
            @RequestParam(required = false) List<Long> bedTypeIds,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) int size
    ) {
        return service.filter(filter, amenityIds, bedTypeIds, page, size);
    }

    @GetMapping("/{id}/with-date")
    @ResponseStatus(HttpStatus.OK)
    public RoomTypeBigDto findById(
            @PathVariable @Min(1) Long id,
            @RequestParam LocalDate checkIn,
            @RequestParam LocalDate checkOut,
            @RequestParam Integer countRooms
    ) {
        return service.getById(id, checkIn, checkOut, countRooms);
    }

    @GetMapping("/{id}/without-date")
    @ResponseStatus(HttpStatus.OK)
    public RoomTypeBigDto findById(
            @PathVariable @Min(1) Long id
    ) {
        return service.getById(id);
    }

    @GetMapping("/by-hotel/{hotelId}")
    @ResponseStatus(HttpStatus.OK)
    public List<RoomTypeShortDto> getByHotel(
            @PathVariable @Min(1) Long hotelId
    ) {
        return service.findAllByHotel(hotelId);
    }
}
