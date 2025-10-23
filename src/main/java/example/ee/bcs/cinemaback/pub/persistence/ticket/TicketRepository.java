package example.ee.bcs.cinemaback.pub.persistence.ticket;

import example.ee.bcs.cinemaback.pub.persistence.seance.Seance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.Instant;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Integer> {


    @Query("select t from Ticket t where t.userId = ?1 and t.seance.startTime >= ?2 order by t.seance.startTime")
    List<Ticket> getAllActiveUserTickets(Integer id, Instant startTime);


    @Query("select t from Ticket t where t.userId = ?1 and t.seance.startTime <= ?2 order by t.seance.startTime")
    List<Ticket> getAllExpiredUserTickets(Integer id, Instant startTime);

    List<Ticket> getTicketsBySeance(Seance seance);
}
