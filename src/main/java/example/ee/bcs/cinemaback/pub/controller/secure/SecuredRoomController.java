package example.ee.bcs.cinemaback.pub.controller.secure;

import example.ee.bcs.cinemaback.pub.service.secure.RoomService;
import example.ee.bcs.cinemaback.pub.service.secure.dto.RoomDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/secured/v1/room")
@AllArgsConstructor
public class SecuredRoomController {

    private final RoomService roomService;

    @GetMapping("/{id}")
    @Operation(summary = "Returns a list of all future seances", description = "If there are no seances, responds with an empty array.")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "OK")})
    public RoomDto secureSeanceRoom(@PathVariable("id") Integer id) {
        return roomService.getRoomSeats(id);
    }
}
