package example.ee.bcs.cinemaback.pub.controller;

import example.ee.bcs.cinemaback.pub.service.seance.dto.SeanceScheduleDto;
import example.ee.bcs.cinemaback.pub.service.seance.SeanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/api/v1/seance")
@RestController
@RequiredArgsConstructor
public class SeanceController {

    private final SeanceService seanceService;

    @GetMapping("/all-future")
    public List<SeanceScheduleDto> getAllFutureSeances() {
        return seanceService.getAllFutureSeances();
    }
}
