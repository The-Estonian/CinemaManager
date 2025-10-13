package example.ee.bcs.cinemaback.pub.service.ticket;

import example.ee.bcs.cinemaback.pub.persistence.seance.Seance;
import example.ee.bcs.cinemaback.pub.persistence.seance.SeanceRepository;
import example.ee.bcs.cinemaback.pub.persistence.seat.Seat;
import example.ee.bcs.cinemaback.pub.persistence.seat.SeatRepository;
import example.ee.bcs.cinemaback.pub.persistence.ticket.Ticket;
import example.ee.bcs.cinemaback.pub.persistence.ticket.TicketRepository;
import example.ee.bcs.cinemaback.pub.persistence.ticket.type.TicketType;
import example.ee.bcs.cinemaback.pub.persistence.ticket.type.TicketTypeRepository;
import example.ee.bcs.cinemaback.pub.persistence.user.User;
import example.ee.bcs.cinemaback.pub.persistence.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.util.List;


@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final SeatRepository seatRepository;
    private final SeanceRepository seanceRepository;
    private final TicketTypeRepository ticketTypeRepository;
    private final TicketMapper ticketMapper;
    private final UserRepository userRepository;

    public List<TicketDto> getAllExpiredUserTickets(String username) {

        User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("USER_NOT_FOUND"));

        List<Ticket> tickets = ticketRepository.getAllExpiredUserTickets(user.getId(), Clock.systemDefaultZone().instant());
        return ticketMapper.toTicketDtoList(tickets);
    }

    public List<TicketDto> getAllActiveUserTickets(String username) {

        User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("USER_NOT_FOUND"));

        List<Ticket> tickets = ticketRepository.getAllActiveUserTickets(user.getId(), Clock.systemDefaultZone().instant());
        return ticketMapper.toTicketDtoList(tickets);
    }

    public void purchaseTickets(List<TicketPurchaseDto> ticketPurchaseDtos) {
        for (TicketPurchaseDto ticketPurchaseDto : ticketPurchaseDtos) {
            Ticket ticket = new Ticket();
            ticket.setTicketType(getTicketType(ticketPurchaseDto));
            ticket.setSeance(getSeance(ticketPurchaseDto));
            ticket.setSeat(getSeat(ticketPurchaseDto));
            ticket.setUserId(getUser(ticketPurchaseDto));
            ticketRepository.save(ticket);
        }
    }

    private Integer getUser(TicketPurchaseDto ticketPurchaseDto) {
        return ticketPurchaseDto.getUserId();
    }

    private Seat getSeat(TicketPurchaseDto ticketPurchaseDto) {
        return seatRepository.findByRoomColAndRow(
                ticketPurchaseDto.getRoomId(),
                ticketPurchaseDto.getSeatCol(),
                ticketPurchaseDto.getSeatRow()).orElseThrow(
                () -> new RuntimeException("SEAT_NOT_FOUND"));
    }

    private Seance getSeance(TicketPurchaseDto ticketPurchaseDto) {
        return seanceRepository.findById(ticketPurchaseDto.getSeanceId()).orElseThrow(
                () -> new RuntimeException("SEANCE_NOT_FOUND")
        );
    }

    private TicketType getTicketType(TicketPurchaseDto ticketPurchaseDto) {
        return ticketTypeRepository.findByName(ticketPurchaseDto.getTicketTypeName()).orElseThrow(
                () -> new RuntimeException("TICKET_TYPE_NOT_FOUND")
        );
    }
}
