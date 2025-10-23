package example.ee.bcs.cinemaback.pub.service.secure;

import example.ee.bcs.cinemaback.pub.persistence.room.Room;
import example.ee.bcs.cinemaback.pub.service.secure.dto.RoomDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface RoomMapper {
    @Mapping(source = "name", target = "roomName")
    @Mapping(source = "rows", target = "rows")
    @Mapping(source = "cols", target = "cols")
    RoomDto toRoomDto(Room room);
}
