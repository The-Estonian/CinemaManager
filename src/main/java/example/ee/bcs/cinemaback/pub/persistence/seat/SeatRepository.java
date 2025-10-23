package example.ee.bcs.cinemaback.pub.persistence.seat;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface SeatRepository extends CrudRepository<Seat, Integer> {

    @Query("select s from Seat s where s.roomId = ?1 and s.col = ?2 and s.row = ?3")
    public Optional<Seat> findByRoomColAndRow(Integer roomId, Integer col, Integer row);

    List<Seat> findByRoomId(Integer roomId);
}
