
package in.railbook.service;

import org.springframework.stereotype.Service;

import in.railbook.model.Passenger;
import in.railbook.repository.PassengerRepository;

@Service
public class PassengerService {

    private final PassengerRepository passengerRepository;

    public PassengerService(PassengerRepository passengerRepository) {
        this.passengerRepository = passengerRepository;
    }

    public int savePassenger(Passenger passenger) {
        return passengerRepository.savePassenger(passenger);
    }
}
