package example.ee.bcs.cinemaback.pub.service.seance;

import example.ee.bcs.cinemaback.pub.persistence.seance.Seance;
import example.ee.bcs.cinemaback.pub.persistence.seance.SeanceRepository;
import example.ee.bcs.cinemaback.pub.service.seance.dto.SeanceScheduleDto;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.util.ArrayList;
import java.util.List;

@Service
public class SeanceService {

    SeanceRepository seanceRepository;
    final SeanceMapper seanceMapper;

    public SeanceService(SeanceRepository seanceRepository, SeanceMapper seanceMapper) {
        this.seanceRepository = seanceRepository;
        this.seanceMapper = seanceMapper;
    }


    public List<SeanceScheduleDto> findAllFutureSeances() {
        List<Seance> seances = seanceRepository.findByStartTimeGreaterThan(Clock.systemDefaultZone().instant());
        return getSeanceScheduleDtos(seances);
    }


    private List<SeanceScheduleDto> getSeanceScheduleDtos(List<Seance> seances) {
        List<SeanceScheduleDto> seanceScheduleDtos = new ArrayList<>();

        for(Seance seance : seances) {
            SeanceScheduleDto seanceScheduleDto = seanceMapper.toScheduleDto(seance);
            seanceScheduleDtos.add(seanceScheduleDto);
        }
        return seanceScheduleDtos;
    }
}
