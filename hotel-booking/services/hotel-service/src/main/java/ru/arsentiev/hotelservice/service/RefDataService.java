package ru.arsentiev.hotelservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.arsentiev.hotelservice.dto.*;
import ru.arsentiev.hotelservice.mapper.*;
import ru.arsentiev.hotelservice.repository.*;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RefDataService {
    private final AmenityRepository amenityRepo;
    private final AmenityMapper amenityMapper;
    private final BedTypeRepository bedTypeRepo;
    private final BedTypeMapper bedTypeMapper;
    private final BookingTypeRepository bookingTypeRepo;
    private final BookingTypeMapper bookingTypeMapper;
    private final PaymentTypeRepository paymentTypeRepo;
    private final PaymentTypeMapper paymentTypeMapper;

    public List<AmenityDto> getAllAmenities() {
        return amenityRepo.findAll()
                .stream()
                .map(amenityMapper::toDto)
                .toList();
    }

    public List<BedTypeDto> getAllBedTypes() {
        return bedTypeRepo.findAll()
                .stream()
                .map(bedTypeMapper::toDto)
                .toList();
    }

    public List<BookingTypeDto> getAllBookingTypes() {
        return bookingTypeRepo.findAll()
                .stream()
                .map(bookingTypeMapper::toDto)
                .toList();
    }

    public List<PaymentTypeDto> getAllPaymentTypes() {
        return paymentTypeRepo.findAll()
                .stream()
                .map(paymentTypeMapper::toDto)
                .toList();
    }
}
