package example.ee.bcs.cinemaback.pub.service.seance;

import example.ee.bcs.cinemaback.pub.persistence.seance.Seance;
import example.ee.bcs.cinemaback.pub.service.seance.dto.SeanceScheduleDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface SeanceMapper {

    @Mapping(source = "id", target = "seanceId")
    @Mapping(source = "room", target = "roomName")
    @Mapping(source = "movie", target = "movieTitle")
    @Mapping(source = "startTime", target = "dateTime")
    @Mapping(source = "language", target = "language")
    @Mapping(source = "subtitles", target = "subtitles")
    SeanceScheduleDto toDto(Seance seance);

    @Mapping(source = "id", target = "seanceId")
    @Mapping(source = "room", target = "roomName")
    @Mapping(source = "movie", target = "movieTitle")
    @Mapping(source = "startTime", target = "dateTime")
    @Mapping(source = "language", target = "language")
    @Mapping(source = "subtitles", target = "subtitles")
    List<SeanceScheduleDto> toDto(List<Seance> seance);
}

