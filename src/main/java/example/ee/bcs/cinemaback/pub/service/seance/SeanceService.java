package example.ee.bcs.cinemaback.pub.service.seance;

import example.ee.bcs.cinemaback.pub.persistence.seance.Seance;
import example.ee.bcs.cinemaback.pub.persistence.seance.SeanceRepository;
import example.ee.bcs.cinemaback.pub.service.seance.dto.SeanceScheduleDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeanceService {

    private final SeanceRepository seanceRepository;
    private final SeanceMapper seanceMapper;

    public List<SeanceScheduleDto> getAllFutureSeances() {
        List<Seance> seances = seanceRepository.getAllFutureSeances();
        return seanceMapper.toDto(seances);
    }
}
