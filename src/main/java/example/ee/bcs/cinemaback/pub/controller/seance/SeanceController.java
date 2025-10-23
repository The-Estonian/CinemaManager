package example.ee.bcs.cinemaback.pub.controller.seance;

import example.ee.bcs.cinemaback.pub.service.seance.SeanceService;
import example.ee.bcs.cinemaback.pub.service.seance.dto.SeanceScheduleDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/seance")
public class SeanceController {

    private final SeanceService seanceService;

    public SeanceController(SeanceService seanceService) {
        this.seanceService = seanceService;
    }

    @GetMapping("/all-future")
    @Operation(summary = "Returns a list of all future seances", description = "If there are no seances, responds with an empty array.")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "OK")})
    public List<SeanceScheduleDto> getAllFutureSeances() {
        return seanceService.findAllFutureSeances();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Returns a seance", description = "If there are no seance, responds with an empty string.")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "OK")})
    public SeanceScheduleDto getFutureSeance(@PathVariable("id") Integer id) {
        return seanceService.findSeance(id);
    }
}
