package example.ee.bcs.cinemaback.pub.service.seance;


import example.ee.bcs.cinemaback.pub.persistence.seance.Seance;
import example.ee.bcs.cinemaback.pub.service.seance.dto.SeanceScheduleDto;
import org.mapstruct.*;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface SeanceMapper {

    DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
    ZoneId TIME_ZONE = ZoneId.of("Europe/Tallinn");

    @Mapping(source = "startTime", target = "dateTime", qualifiedByName = "instantToDateTime")
    @Mapping(source = "movie.title", target = "movieTitle")
    @Mapping(source = "movie.id", target = "movieId")
    @Mapping(source = "movie.genre.name", target = "movieGenreName")
    @Mapping(source = "movie.runtime", target = "movieRuntime")
    @Mapping(source = "room", target = "roomName")
    @Mapping(source = "id", target = "seanceId")

    SeanceScheduleDto toScheduleDto(Seance seance);

    @Named("instantToDateTime")
    static String instantToDateTime(Instant instant) {
        return instant == null ? null : instant.atZone(TIME_ZONE).format(DATE_TIME_FORMATTER);
    }
}
