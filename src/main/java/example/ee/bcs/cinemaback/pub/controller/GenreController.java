package example.ee.bcs.cinemaback.pub.controller;

import example.ee.bcs.cinemaback.pub.persistence.genre.Genre;
import example.ee.bcs.cinemaback.pub.service.genre.GenreService;
import example.ee.bcs.cinemaback.pub.service.genre.dto.GenreDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/api/v1/genre")
@RestController
@RequiredArgsConstructor
public class GenreController {

    private final GenreService genreService;

    @GetMapping("/all")
    public List<GenreDto> getAllGenres() {
        return genreService.returnAllGenres();
    }

}
