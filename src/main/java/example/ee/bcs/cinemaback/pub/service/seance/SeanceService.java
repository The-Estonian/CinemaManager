package example.ee.bcs.cinemaback.pub.service.seance;

import example.ee.bcs.cinemaback.pub.persistence.seance.Seance;
import example.ee.bcs.cinemaback.pub.persistence.seance.SeanceRepository;
import example.ee.bcs.cinemaback.pub.service.seance.dto.SeanceScheduleDto;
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

    public List<SeanceScheduleDto> findAllFutureSeances() {
        List<Seance> seances = seanceRepository.findByStartTimeGreaterThan(Clock.systemDefaultZone().instant());
        return getSeanceScheduleDtos(seances);
    }

    public List<SeanceScheduleDto> findAllFutureSeancesOfMovie(Integer id) {
        List<Seance> seances = seanceRepository.findByStartTimeGreaterThanAndMovie_Id((Clock.systemDefaultZone().instant()), id);
        return getSeanceScheduleDtos(seances);
    }


    public List<SeanceScheduleDto> findAllSeances() {
        List<Seance> seances = seanceRepository.findAll();
        return getSeanceScheduleDtos(seances);
    }

    private List<SeanceScheduleDto> getSeanceScheduleDtos(List<Seance> seances) {
        List<SeanceScheduleDto> seanceScheduleDtos = new ArrayList<>();

        for (Seance seance : seances) {
            SeanceScheduleDto seanceScheduleDto = seanceMapper.toScheduleDto(seance);
            seanceScheduleDtos.add(seanceScheduleDto);
        }
        return seanceScheduleDtos;
    }
}
