package example.ee.bcs.cinemaback.pub.controller;

import example.ee.bcs.cinemaback.pub.persistence.movie.Movie;
import example.ee.bcs.cinemaback.pub.persistence.seance.Seance;
import example.ee.bcs.cinemaback.pub.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/api/v1/movie")
@RestController
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @GetMapping("/all")
    public List<Movie> getAllActiveMovies() {
        return movieService.returnAllActiveMovies();
    }

}
