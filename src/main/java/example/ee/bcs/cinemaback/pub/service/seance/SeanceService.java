package example.ee.bcs.cinemaback.pub.service.seance;

import example.ee.bcs.cinemaback.pub.persistence.room.Room;
import example.ee.bcs.cinemaback.pub.persistence.room.RoomRepository;
import example.ee.bcs.cinemaback.pub.persistence.seance.Seance;
import example.ee.bcs.cinemaback.pub.persistence.seance.SeanceRepository;
import example.ee.bcs.cinemaback.pub.persistence.ticket.Ticket;
import example.ee.bcs.cinemaback.pub.persistence.ticket.TicketRepository;
import example.ee.bcs.cinemaback.pub.service.seance.dto.SeanceScheduleDto;
import example.ee.bcs.cinemaback.pub.utils.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SeanceService {

    private final SeanceRepository seanceRepository;
    private final SeanceMapper seanceMapper;
    private final RoomRepository roomRepository;
    private final TicketRepository ticketRepository;

    public List<SeanceScheduleDto> findAllFutureSeances() {
        List<Seance> seances = seanceRepository.findByStartTimeGreaterThan(Clock.systemDefaultZone().instant());
        return getSeanceScheduleDtos(seances);
    }


    public List<SeanceScheduleDto> findAllSeances() {
        List<Seance> seances = seanceRepository.findAll();
        return getSeanceScheduleDtos(seances);
    }

    public SeanceScheduleDto findSeance(Integer id) {
        Seance seance = seanceRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Seance not found"));
        SeanceScheduleDto seanceScheduleDto = seanceMapper.toScheduleDto(seance);

        Room getRoom = roomRepository.findByName(seanceScheduleDto.getRoomName());
        seanceScheduleDto.setTotalSeats(getRoom.getRows() * getRoom.getCols());

        List<Ticket> tickets = ticketRepository.findAllBySeance_Id(seanceScheduleDto.getSeanceId());
        Integer countTickets = 0;

        for (Ticket ticket : tickets) {
            if (ticket.getSeance().equals(seance)) {
                countTickets++;
            }
        }
        seanceScheduleDto.setAvailableSeats(getRoom.getRows() * getRoom.getCols() - countTickets);

        return seanceScheduleDto;
    }

    private List<SeanceScheduleDto> getSeanceScheduleDtos(List<Seance> seances) {
        List<SeanceScheduleDto> seanceScheduleDtos = new ArrayList<>();

        for (Seance seance : seances) {
            SeanceScheduleDto seanceScheduleDto = seanceMapper.toScheduleDto(seance);

            Room getRoom = roomRepository.findByName(seanceScheduleDto.getRoomName());
            seanceScheduleDto.setTotalSeats(getRoom.getRows() * getRoom.getCols());

            List<Ticket> tickets = ticketRepository.findAllBySeance_Id(seanceScheduleDto.getSeanceId());
            Integer countTickets = 0;

            for (Ticket ticket : tickets) {
                if (ticket.getSeance().equals(seance)) {
                    countTickets++;
                }
            }

            seanceScheduleDto.setAvailableSeats(getRoom.getRows() * getRoom.getCols() - countTickets);
            seanceScheduleDtos.add(seanceScheduleDto);
        }
        return seanceScheduleDtos;
    }
}
