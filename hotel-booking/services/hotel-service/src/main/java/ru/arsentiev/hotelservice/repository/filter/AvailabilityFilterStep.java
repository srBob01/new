package ru.arsentiev.hotelservice.repository.filter;

import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.arsentiev.hotelservice.dto.RoomFilterWithList;
import ru.arsentiev.hotelservice.model.QRoomTypeAvailability;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
@RequiredArgsConstructor
public class AvailabilityFilterStep implements RoomFilterStep {
    private final JPAQueryFactory query;
    private final QRoomTypeAvailability rta = QRoomTypeAvailability.roomTypeAvailability;

    @Override
    public boolean applicable(RoomFilterWithList filter) {
        return filter.getCheckIn() != null && filter.getCheckOut() != null;
    }

    @Override
    public List<Long> apply(RoomFilterWithList filter) {
        long days = ChronoUnit.DAYS.between(filter.getCheckIn(), filter.getCheckOut());
        return query.select(rta.roomType.id)
                .from(rta)
                .where(rta.date.between(filter.getCheckIn(),
                                filter.getCheckOut().minusDays(1))
                        .and(rta.availableRooms.goe(filter.getCountRooms())))
                .groupBy(rta.roomType.id)
                .having(rta.count().eq(days))
                .fetch();
    }
}
