package ru.arsentiev.hotelservice.repository.filter;

import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.arsentiev.hotelservice.dto.RoomFilterWithList;
import ru.arsentiev.hotelservice.model.QAmenity;
import ru.arsentiev.hotelservice.model.QRoomTypeAmenity;

import java.util.List;

@Component
@RequiredArgsConstructor
public class AmenityFilterStep implements RoomFilterStep {
    private final JPAQueryFactory query;
    private final QRoomTypeAmenity rtaEnt = QRoomTypeAmenity.roomTypeAmenity;
    private final QAmenity am = QAmenity.amenity;

    @Override
    public boolean applicable(RoomFilterWithList filter) {
        return filter.getAmenityIds() != null && !filter.getAmenityIds().isEmpty();
    }

    @Override
    public List<Long> apply(RoomFilterWithList filter) {
        return query.select(rtaEnt.roomType.id)
                .from(rtaEnt)
                .join(rtaEnt.amenity, am)
                .where(am.id.in(filter.getAmenityIds()))
                .groupBy(rtaEnt.roomType.id)
                .having(am.id.countDistinct()
                        .eq((long) filter.getAmenityIds().size()))
                .fetch();
    }
}
