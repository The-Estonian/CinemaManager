package example.ee.bcs.cinemaback.pub.persistence.seat;

import example.ee.bcs.cinemaback.pub.persistence.room.Room;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "seat")
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seat_id_gen")
    @SequenceGenerator(name = "seat_id_gen", sequenceName = "seat_id_seq", allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @NotNull
    @Column(name = "col", nullable = false)
    private Integer col;

    @NotNull
    @Column(name = "\"row\"", nullable = false)
    private Integer row;

}