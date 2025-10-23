package example.ee.bcs.cinemaback.pub.service.secure.dto;

import example.ee.bcs.cinemaback.pub.persistence.seat.Seat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class RoomDto implements Serializable {
    private String roomName;
    private Integer rows;
    private Integer cols;
    private List<SeatDto> seats;
}
