package example.ee.bcs.cinemaback.pub.controller.genre;

import example.ee.bcs.cinemaback.pub.service.genre.GenreService;
import example.ee.bcs.cinemaback.pub.service.genre.dto.GenreDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/api/v1/genre")
@RestController
public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping("/all")
    @Operation(
            summary = "Fetches all genres from the system (genre table in the database).",
            description = "Returns information including genreId and genreName.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK")})
    public List<GenreDto> getAllGenres() {
        return genreService.getAllGenres();
    }
}
