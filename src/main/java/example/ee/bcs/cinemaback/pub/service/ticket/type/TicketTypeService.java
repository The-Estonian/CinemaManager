package example.ee.bcs.cinemaback.pub.service.ticket.type;

import example.ee.bcs.cinemaback.pub.persistence.ticket.type.TicketTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketTypeService {

    private final TicketTypeMapper ticketTypeMapper;
    private final TicketTypeRepository ticketTypeRepository;

    public List<TicketTypeDto> getAllTicketTypes() {
        return ticketTypeMapper.toDto(ticketTypeRepository.findAllPriceDescending());
    }
}
