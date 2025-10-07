package example.ee.bcs.cinemaback.pub.persistence.seance;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SeanceRepository extends JpaRepository<Seance, Integer> {

    @Query(value = "SELECT * FROM seance WHERE start_time > NOW()", nativeQuery = true)
    List<Seance> getAllFutureSeances();
}
