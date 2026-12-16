
package in.railbook.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.railbook.model.Train;
import in.railbook.repository.TrainRepository;

@Service
public class TrainService {

    private final TrainRepository trainRepository;

    public TrainService(TrainRepository trainRepository) {
        this.trainRepository = trainRepository;
    }

    public List<Train> searchTrains(String source, String destination) {
        return trainRepository.searchTrains(source, destination);
    }
}
