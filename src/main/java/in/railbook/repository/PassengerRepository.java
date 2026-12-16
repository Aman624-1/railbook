
package in.railbook.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import in.railbook.model.Passenger;

@Repository
public class PassengerRepository {

    private final JdbcTemplate jdbcTemplate;

    public PassengerRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int savePassenger(Passenger passenger) {

        String sql = "INSERT INTO passengers "
                + "(booking_id, passenger_name, age, gender, berth_preference) "
                + "VALUES (?, ?, ?, ?, ?)";

        return jdbcTemplate.update(
                sql,
                passenger.getBookingId(),
                passenger.getPassengerName(),
                passenger.getAge(),
                passenger.getGender(),
                passenger.getBerthPreference()
        );
    }
}
