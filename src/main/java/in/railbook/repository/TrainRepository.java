
package in.railbook.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import in.railbook.model.Train;

@Repository
public class TrainRepository {

    private final JdbcTemplate jdbcTemplate;

    public TrainRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public List<Train> searchTrains(String source, String destination) {

        String sql = "SELECT * FROM trains WHERE source = ? AND destination = ?";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            return new Train(
                    rs.getInt("train_id"),
                    rs.getString("train_number"),
                    rs.getString("train_name"),
                    rs.getString("source"),
                    rs.getString("destination")
            );

        }, source, destination);
    }

}
