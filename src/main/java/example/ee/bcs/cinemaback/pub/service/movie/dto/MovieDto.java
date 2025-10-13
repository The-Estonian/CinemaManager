package example.ee.bcs.cinemaback.pub.service.movie.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
public class MovieDto implements Serializable {
    private Integer id;
    private String title;
    private Integer runtime;
    private String director;
    private Integer genreId;
    private String posterImage;
    private String youtubeLink;
    private String description;
}
