package example.ee.bcs.cinemaback.pub.service.genre.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;

@Value
public class GenreDto implements Serializable {
    Integer id;
    @NotNull
    @Size(max = 255)
    String name;
}
