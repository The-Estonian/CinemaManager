package example.ee.bcs.cinemaback.pub.persistence.seat;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "seat")
@Data
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;


    @Column(name = "room_id")
    private Integer roomId;

    @Column(name = "col")
    private Integer col;

    @Column(name = "row")
    private Integer row;
}
