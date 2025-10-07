package example.ee.bcs.cinemaback.pub.service;

import example.ee.bcs.cinemaback.pub.persistence.seance.Seance;
import example.ee.bcs.cinemaback.pub.persistence.seance.SeanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeanceService {

    private final SeanceRepository seanceRepository;

    public List<Seance> getAllFutureSeances() {
        return seanceRepository.getAllFutureSeances();
    }
}
