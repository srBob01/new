package ru.arsentiev.hotelservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.arsentiev.hotelservice.dto.*;
import ru.arsentiev.hotelservice.service.RefDataService;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/ref")
@RequiredArgsConstructor
public class RefDataController {

    private final RefDataService refDataService;

    @GetMapping("/amenities")
    @ResponseStatus(HttpStatus.OK)
    public List<AmenityDto> listAmenities() {
        return refDataService.getAllAmenities();
    }

    @GetMapping("/bed-types")
    @ResponseStatus(HttpStatus.OK)
    public List<BedTypeDto> listBedTypes() {
        return refDataService.getAllBedTypes();
    }

    @GetMapping("/booking-types")
    @ResponseStatus(HttpStatus.OK)
    public List<BookingTypeDto> listBookingTypes() {
        return refDataService.getAllBookingTypes();
    }

    @GetMapping("/payment-types")
    @ResponseStatus(HttpStatus.OK)
    public List<PaymentTypeDto> listPaymentTypes() {
        return refDataService.getAllPaymentTypes();
    }

    @GetMapping("/hotel-sort-types")
    @ResponseStatus(HttpStatus.OK)
    public List<HotelSortType> listHotelSortTypes() {
        return Arrays.asList(HotelSortType.values());
    }

    @GetMapping("/room-sort-types")
    @ResponseStatus(HttpStatus.OK)
    public List<RoomSortType> listRoomSortTypes() {
        return Arrays.asList(RoomSortType.values());
    }
}
