package example.ee.bcs.cinemaback.pub.service.movie;

import example.ee.bcs.cinemaback.pub.persistence.movie.Movie;
import example.ee.bcs.cinemaback.pub.persistence.movie.MovieRepository;
import example.ee.bcs.cinemaback.pub.service.movie.dto.MovieDto;
import example.ee.bcs.cinemaback.pub.utils.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    public List<MovieDto> getAllMovies() {
        List<Movie> movies = movieRepository.findAllActiveMovies();

        return movieMapper.toMovieDtoList(movies);
    }

    public MovieDto getMovie(Integer movieId) {
        Movie movie = movieRepository.findById(movieId).orElseThrow(() -> new ResourceNotFoundException("Movie not found"));
        return movieMapper.toMovieDto(movie);
    }
}
