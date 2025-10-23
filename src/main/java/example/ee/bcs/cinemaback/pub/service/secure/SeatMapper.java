package example.ee.bcs.cinemaback.pub.service.secure;

import example.ee.bcs.cinemaback.pub.persistence.seat.Seat;
import example.ee.bcs.cinemaback.pub.service.secure.dto.SeatDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface SeatMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "row", target = "row")
    @Mapping(source = "col", target = "col")
    SeatDto toSeatDto(Seat seat);
}
