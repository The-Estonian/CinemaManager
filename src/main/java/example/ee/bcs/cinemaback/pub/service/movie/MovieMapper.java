package example.ee.bcs.cinemaback.pub.service.movie;

import example.ee.bcs.cinemaback.pub.persistence.movie.Movie;
import example.ee.bcs.cinemaback.pub.service.movie.dto.MovieDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface MovieMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "title", target = "title")
    @Mapping(source = "runtime", target = "runtime")
    @Mapping(source = "director", target = "director")
    @Mapping(source = "genre.id", target = "genreId")
    @Mapping(source = "posterImage", target = "posterImage")
    @Mapping(source = "youtubeLink", target = "youtubeLink")
    @Mapping(source = "description", target = "description")
    MovieDto toDto(Movie movie);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "title", target = "title")
    @Mapping(source = "runtime", target = "runtime")
    @Mapping(source = "director", target = "director")
    @Mapping(source = "genre.id", target = "genreId")
    @Mapping(source = "posterImage", target = "posterImage")
    @Mapping(source = "youtubeLink", target = "youtubeLink")
    @Mapping(source = "description", target = "description")
    List<MovieDto> toDto(List<Movie> movies);

}
