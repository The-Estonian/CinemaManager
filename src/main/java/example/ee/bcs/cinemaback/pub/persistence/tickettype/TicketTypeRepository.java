package example.ee.bcs.cinemaback.pub.persistence.tickettype;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketTypeRepository extends JpaRepository<TicketType, Integer> {
}
