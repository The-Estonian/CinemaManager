package example.ee.bcs.cinemaback.pub.service.movie;

import example.ee.bcs.cinemaback.pub.persistence.movie.Movie;
import example.ee.bcs.cinemaback.pub.service.movie.dto.MovieDto;
import example.ee.bcs.cinemaback.pub.utils.ImageUtil;
import org.mapstruct.*;

import java.util.List;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface MovieMapper {

    @Named("imageStringToByteArray")
    static byte[] imageStringToByteArray(String imageString) {
        return imageString == null ? null : ImageUtil.base64ImageDataToByteArray(imageString);
    }

    @Named("byteArrayToImageString")
    static String byteArrayToImageString(byte[] imageByteArray) {
        return imageByteArray == null ? null : ImageUtil.byteArrayToBase64ImageData(imageByteArray);
    }

    @Mapping(source = "id", target = "id")
    @Mapping(source = "title", target = "title")
    @Mapping(source = "runtime", target = "runtime")
    @Mapping(source = "director", target = "director")
    @Mapping(source = "youtubeLink", target = "youtubeLink")
    @Mapping(source = "genreId", target = "genre.id")
    @Mapping(source = "description", target = "description")
    @Mapping(source = "posterImage", target = "posterImage", qualifiedByName = "imageStringToByteArray")
    Movie toMovie(MovieDto movieDto);

    @Mapping(source = "title", target = "title")
    @Mapping(source = "genre.id", target = "genreId")
    @Mapping(source = "youtubeLink", target = "youtubeLink")
    @Mapping(source = "runtime", target = "runtime")
    @Mapping(source = "director", target = "director")
    @Mapping(source = "description", target = "description")
    @Mapping(source = "posterImage", target = "posterImage", qualifiedByName = "byteArrayToImageString")
    MovieDto toMovieDto(Movie movie);

    List<MovieDto> toMovieDtoList(List<Movie> movies);
}
