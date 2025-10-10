package example.ee.bcs.cinemaback.pub.service.genre;

import example.ee.bcs.cinemaback.pub.persistence.genre.Genre;
import example.ee.bcs.cinemaback.pub.persistence.genre.GenreRepository;
import example.ee.bcs.cinemaback.pub.service.genre.dto.GenreDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreService {
    private final GenreRepository genreRepository;
    private final GenreMapper genreMapper;

    public List<GenreDto> returnAllGenres() {
        return genreMapper.toDto(genreRepository.findAll());
    }
}
