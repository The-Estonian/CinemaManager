package example.ee.bcs.cinemaback.pub.service.seance.dto;

import lombok.*;

import java.io.Serializable;


@NoArgsConstructor
@AllArgsConstructor
@Data
public class SeanceScheduleDto implements Serializable {
    private Integer seanceId;
    private String roomName;
    private Integer movieId;
    private String movieTitle;
    private String dateTime;
    private String language;
    private String subtitles;
    private String movieGenreName;
    private Integer movieRuntime;
    private Integer totalSeats;
    private Integer availableSeats;
}
