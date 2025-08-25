package ru.arsentiev.hotelservice.controller;

import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Slice;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.arsentiev.hotelservice.dto.HotelBigDto;
import ru.arsentiev.hotelservice.dto.HotelFilter;
import ru.arsentiev.hotelservice.dto.HotelShortDto;
import ru.arsentiev.hotelservice.service.HotelService;

@RestController
@RequestMapping("/api/hotels")
@Validated
@RequiredArgsConstructor
public class HotelController {
    private final HotelService service;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Slice<HotelShortDto> filter(
            @ModelAttribute HotelFilter filter,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) int size
    ) {
        return service.filter(filter, page, size);
    }

    @GetMapping("/{id}/short")
    @ResponseStatus(HttpStatus.OK)
    public HotelShortDto getShort(
            @PathVariable @Min(1) Long id
    ) {
        return service.getShortById(id);
    }

    @GetMapping("/{id}/big")
    @ResponseStatus(HttpStatus.OK)
    public HotelBigDto getBig(
            @PathVariable @Min(1) Long id
    ) {
        return service.getBigById(id);
    }
}

