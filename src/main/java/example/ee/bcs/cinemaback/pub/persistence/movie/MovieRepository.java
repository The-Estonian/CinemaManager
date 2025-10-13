package example.ee.bcs.cinemaback.pub.persistence.movie;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Integer> {

    @Query("select m from Movie m where m.status = 'A' order by m.title")
    List<Movie> findAllActiveMovies();

}
