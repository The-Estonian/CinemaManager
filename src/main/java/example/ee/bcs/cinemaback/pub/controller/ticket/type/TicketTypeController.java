package example.ee.bcs.cinemaback.pub.controller.ticket.type;

import example.ee.bcs.cinemaback.pub.service.ticket.type.TicketTypeDto;
import example.ee.bcs.cinemaback.pub.service.ticket.type.TicketTypeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/secured/v1/ticket/type")
@RestController
public class TicketTypeController {

    private final TicketTypeService ticketService;

    public TicketTypeController(TicketTypeService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping("/all")
    public List<TicketTypeDto> getAllTicketTypes() {
        return ticketService.getAllTicketTypes();
    }
}
