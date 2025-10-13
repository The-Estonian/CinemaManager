package example.ee.bcs.cinemaback.pub.persistence.ticket.type;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface TicketTypeRepository extends JpaRepository<TicketType, Integer> {

    @Query("select t from TicketType t order by t.price desc")
    List<TicketType> findAllPriceDescending();

    @Query("select t from TicketType t where t.name = ?1")
    Optional<TicketType> findByName(String ticketTypeName);

}
