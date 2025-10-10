package example.ee.bcs.cinemaback.pub.service.movie.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class MovieDto {
    private Integer id;
    private String title;
    private Integer runtime;
    private String director;
    private Integer genreId;
    private byte[] posterImage;
    private String youtubeLink;
    private String description;
}
