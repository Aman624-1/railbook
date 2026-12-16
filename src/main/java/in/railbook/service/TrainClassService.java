
package in.railbook.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.railbook.model.TrainClass;
import in.railbook.repository.TrainClassRepository;

@Service
public class TrainClassService {

    private final TrainClassRepository trainClassRepository;

    public TrainClassService(TrainClassRepository trainClassRepository) {
        this.trainClassRepository = trainClassRepository;
    }

    public List<TrainClass> getClassesByTrainId(int trainId) {
        return trainClassRepository.getClassesByTrainId(trainId);
    }

    public TrainClass getClassById(int classId) {
        return trainClassRepository.getClassById(classId);
    }

}
