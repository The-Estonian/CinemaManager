package example.ee.bcs.cinemaback.pub.service;

import example.ee.bcs.cinemaback.pub.persistence.genre.Genre;
import example.ee.bcs.cinemaback.pub.persistence.genre.GenreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreService {
    private final GenreRepository genreRepository;

    public List<Genre>returnAllGenres(){
        return genreRepository.findAll();
    }
}
