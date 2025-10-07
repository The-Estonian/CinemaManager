package example.ee.bcs.cinemaback.pub.persistence.room;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "room")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "room_id_gen")
    @SequenceGenerator(name = "room_id_gen", sequenceName = "room_id_seq", allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 255)
    @NotNull
    @Column(name = "name", nullable = false)
    private String name;

    @NotNull
    @Column(name = "rows", nullable = false)
    private Integer rows;

    @NotNull
    @Column(name = "cols", nullable = false)
    private Integer cols;

}