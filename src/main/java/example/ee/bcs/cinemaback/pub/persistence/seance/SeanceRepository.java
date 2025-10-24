package example.ee.bcs.cinemaback.pub.persistence.seance;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.Instant;
import java.util.List;

public interface SeanceRepository extends JpaRepository<Seance, Integer> {

    @Query("select s from Seance s where s.startTime > ?1 and s.status = 'A' order by s.startTime")
    List<Seance> findByStartTimeGreaterThan(Instant startTime);

    List<Seance> findByStartTimeGreaterThanAndMovie_Id(Instant startTimeIsGreaterThan, Integer movieId);
}
