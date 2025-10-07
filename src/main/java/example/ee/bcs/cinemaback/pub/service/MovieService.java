package example.ee.bcs.cinemaback.pub.service;

import example.ee.bcs.cinemaback.pub.persistence.movie.Movie;
import example.ee.bcs.cinemaback.pub.persistence.movie.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;

    public List<Movie> returnAllActiveMovies(){
        return movieRepository.findAllActiveMovies();
    }
}
