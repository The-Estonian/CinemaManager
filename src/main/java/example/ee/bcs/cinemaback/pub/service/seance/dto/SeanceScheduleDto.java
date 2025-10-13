package example.ee.bcs.cinemaback.pub.service.seance.dto;

import lombok.*;

import java.io.Serializable;


@NoArgsConstructor
@AllArgsConstructor
@Data
public class SeanceScheduleDto implements Serializable {

    private Integer seanceId;
    private String roomName;
    private String movieTitle;
    private String dateTime;
    private String language;
    private String subtitles;
}
