package example.ee.bcs.cinemaback.pub.service.secure;

import example.ee.bcs.cinemaback.pub.persistence.room.Room;
import example.ee.bcs.cinemaback.pub.persistence.room.RoomRepository;
import example.ee.bcs.cinemaback.pub.persistence.seance.Seance;
import example.ee.bcs.cinemaback.pub.persistence.seance.SeanceRepository;
import example.ee.bcs.cinemaback.pub.persistence.seat.Seat;
import example.ee.bcs.cinemaback.pub.persistence.seat.SeatRepository;
import example.ee.bcs.cinemaback.pub.persistence.ticket.Ticket;
import example.ee.bcs.cinemaback.pub.persistence.ticket.TicketRepository;
import example.ee.bcs.cinemaback.pub.service.secure.dto.RoomDto;
import example.ee.bcs.cinemaback.pub.service.secure.dto.SeatDto;
import example.ee.bcs.cinemaback.pub.utils.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {
    private final RoomRepository roomRepository;
    private final SeanceRepository seanceRepository;
    private final SeatRepository seatRepository;
    private final TicketRepository ticketRepository;
    private final RoomMapper roomMapper;
    private final SeatMapper seatMapper;

    public RoomDto getRoomSeats(Integer id) {
        Seance findSeance = seanceRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Room not found"));
        Room room = roomRepository.findByName(findSeance.getRoom());
        RoomDto roomDto = roomMapper.toRoomDto(room);

        List<Seat> seanceSeats = seatRepository.findByRoomId(room.getId());
        List<Ticket> roomTickets = ticketRepository.getTicketsBySeance(findSeance);

        List<SeatDto> seatDto = seanceSeats.stream().map(seat -> {
            SeatDto checkedSeat = seatMapper.toSeatDto(seat);
            boolean isSeatTaken = roomTickets.stream().anyMatch(ticket -> ticket.getSeat().getId().equals(checkedSeat.getId()));
            checkedSeat.setAvailable(!isSeatTaken);
            checkedSeat.setSelected(false);
            return checkedSeat;
        }).toList();

        roomDto.setSeats(seatDto);
        return roomDto;
    }
}

