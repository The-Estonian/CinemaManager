package example.ee.bcs.cinemaback.pub.service.genre;

import example.ee.bcs.cinemaback.pub.persistence.genre.GenreRepository;
import example.ee.bcs.cinemaback.pub.service.genre.dto.GenreDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GenreService {

    GenreMapper genreMapper;
    GenreRepository genreRepository;

    public GenreService(GenreMapper genreMapper, GenreRepository genreRepository) {
        this.genreMapper = genreMapper;
        this.genreRepository = genreRepository;
    }

    public List<GenreDto> getAllGenres() {
        return genreMapper.toDto(genreRepository.findAllAlphabetic());
    }
}
