package example.ee.bcs.cinemaback.pub.service.seance.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Setter
@Getter
@NoArgsConstructor
public class SeanceScheduleDto {
    private Integer seanceId;
    private String roomName;
    private String movieTitle;
    private Instant dateTime;
    private String language;
    private String subtitles;
}
