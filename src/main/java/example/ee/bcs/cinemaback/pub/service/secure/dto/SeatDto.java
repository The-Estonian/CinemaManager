package example.ee.bcs.cinemaback.pub.service.secure.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class SeatDto {
    private Integer id;
    private Integer row;
    private Integer col;
    private boolean available;
    private boolean selected;
}
