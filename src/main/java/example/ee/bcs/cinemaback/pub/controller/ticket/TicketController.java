package example.ee.bcs.cinemaback.pub.controller.ticket;


import example.ee.bcs.cinemaback.pub.service.ticket.TicketDto;
import example.ee.bcs.cinemaback.pub.service.ticket.TicketPurchaseDto;
import example.ee.bcs.cinemaback.pub.service.ticket.TicketService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RequestMapping("/secured/v1/ticket")
@RestController
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping("/all-active")
    @Operation(summary = "Returns all active tickets for logged in user",
            description = """
                    Returns all active tickets for logged in user in the system.
                    If the user has no active tickets, returns an empty array.""")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "OK")})
    public List<TicketDto> getAllActiveUserTickets(Principal principal) {
        return ticketService.getAllActiveUserTickets(principal.getName());
    }


    @PostMapping("/purchase")
    @Operation(summary = "Purchases tickets",
            description = "The ticket is active until the start of the seance.")
    public void purchaseTicket(@RequestBody List<TicketPurchaseDto> ticketPurchaseDtos) {
        ticketService.purchaseTickets(ticketPurchaseDtos);
    }

    @GetMapping("/all-expired")
    @Operation(summary = "Returns all expired tickets for logged in user in the system",
            description = """
                    Returns all expired tickets for logged in user in the system.
                    If the user has no expired tickets, returns an empty array.""")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "OK")})
    public List<TicketDto> getAllExpiredUserTickets(Principal principal) {
        return ticketService.getAllExpiredUserTickets(principal.getName());
    }
}
