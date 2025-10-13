package example.ee.bcs.cinemaback.pub.service.genre;

import example.ee.bcs.cinemaback.pub.persistence.genre.GenreRepository;
import example.ee.bcs.cinemaback.pub.service.genre.dto.GenreDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreService {

    private final GenreMapper genreMapper;
    private final GenreRepository genreRepository;

    public List<GenreDto> getAllGenres() {
        return genreMapper.toDto(genreRepository.findAllAlphabetic());
    }
}
