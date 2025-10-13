package example.ee.bcs.cinemaback.pub.persistence.seance;

import example.ee.bcs.cinemaback.pub.persistence.movie.Movie;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "seance")
public class Seance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @NotNull
    @Column(name = "room", nullable = false)
    private String room;

    @NotNull
    @JoinColumn(name = "movie_id")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Movie movie;

    @NotNull
    @Column(name = "start_time", nullable = false)
    private Instant startTime;

    @Size(max = 255)
    @NotNull
    @Column(name = "language", nullable = false)
    private String language;

    @Size(max = 255)
    @NotNull
    @Column(name = "subtitles", nullable = false)
    private String subtitles;

    @Size(max = 1)
    @NotNull
    @Column(name = "status", nullable = false, length = 1)
    private String status;

}
