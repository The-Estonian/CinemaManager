package example.ee.bcs.cinemaback.pub.service.genre;

import example.ee.bcs.cinemaback.pub.persistence.genre.Genre;
import example.ee.bcs.cinemaback.pub.service.genre.dto.GenreDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface GenreMapper {


    GenreDto toDto(Genre genre);
    List<GenreDto> toDto(List<Genre> genre);

}
