package ru.arsentiev.hotelservice.repository.filter;

import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.arsentiev.hotelservice.dto.RoomFilterWithList;
import ru.arsentiev.hotelservice.model.*;
import ru.arsentiev.hotelservice.predicate.QPredicates;

import java.util.List;

@Component
@RequiredArgsConstructor
public class BasicFilterStep implements RoomFilterStep {
    private final JPAQueryFactory query;
    private final QRoomType rt = QRoomType.roomType;
    private final QHotel h = QHotel.hotel;
    private final QCity c = QCity.city;

    @Override
    public boolean applicable(RoomFilterWithList filter) {
        return true;
    }

    @Override
    public List<Long> apply(RoomFilterWithList filter) {
        Predicate p = QPredicates.builder()
                .add(filter.getCityName(), c.name::containsIgnoreCase)
                .add(filter.getHotelName(), h.name::containsIgnoreCase)
                .add(filter.getStarsMin(), h.stars::goe)
                .add(filter.getMaxOccupancy(), rt.maxOccupancy::eq)
                .add(filter.getBookingTypeId(), h.bookingType.id::eq)
                .add(filter.getPaymentTypeId(), h.paymentType.id::eq)
                .buildAnd();

        var q = query.select(rt.id)
                .from(rt)
                .join(rt.hotel, h)
                .where(p);
        return q.fetch();
    }
}
