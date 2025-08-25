package ru.arsentiev.hotelservice.repository.filter;

import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.arsentiev.hotelservice.dto.RoomFilterWithList;
import ru.arsentiev.hotelservice.model.QRoomTypeBed;

import java.util.List;

@Component
@RequiredArgsConstructor
public class BedFilterStep implements RoomFilterStep {
    private final JPAQueryFactory query;
    private final QRoomTypeBed rtb = QRoomTypeBed.roomTypeBed;

    @Override
    public boolean applicable(RoomFilterWithList filter) {
        return filter.getBedTypeIds() != null && !filter.getBedTypeIds().isEmpty();
    }

    @Override
    public List<Long> apply(RoomFilterWithList filter) {
        return query.select(rtb.roomType.id)
                .from(rtb)
                .where(rtb.bedType.id.in(filter.getBedTypeIds()))
                .groupBy(rtb.roomType.id)
                .having(rtb.bedType.id.countDistinct()
                        .eq((long) filter.getBedTypeIds().size()))
                .fetch();
    }
}
