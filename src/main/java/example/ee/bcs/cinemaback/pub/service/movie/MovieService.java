package example.ee.bcs.cinemaback.pub.service.movie;

import example.ee.bcs.cinemaback.pub.persistence.movie.Movie;
import example.ee.bcs.cinemaback.pub.persistence.movie.MovieRepository;
import example.ee.bcs.cinemaback.pub.service.movie.dto.MovieDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    public MovieService(MovieRepository movieRepository, MovieMapper movieMapper) {
        this.movieRepository = movieRepository;
        this.movieMapper = movieMapper;
    }


    public List<MovieDto> getAllMovies() {
        List<Movie> movies = movieRepository.findAllActiveMovies();

        return movieMapper.toMovieDtoList(movies);
    }
}
