package example.ee.bcs.cinemaback.pub.persistence.movie;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Integer> {
    @Query(value = "SELECT * FROM movie WHERE status = 'A'", nativeQuery = true)
    List<Movie> findAllActiveMovies();
}
