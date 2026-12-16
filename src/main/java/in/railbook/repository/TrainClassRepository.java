
package in.railbook.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import in.railbook.model.TrainClass;

@Repository
public class TrainClassRepository {

    private final JdbcTemplate jdbcTemplate;

    public TrainClassRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<TrainClass> getClassesByTrainId(int trainId) {

        String sql = "SELECT * FROM train_classes WHERE train_id = ?";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            return new TrainClass(
                    rs.getInt("class_id"),
                    rs.getInt("train_id"),
                    rs.getString("class_code"),
                    rs.getString("class_name"),
                    rs.getBigDecimal("fare"),
                    rs.getInt("available_seats")
            );

        }, trainId);
    }

    public TrainClass getClassById(int classId) {

        String sql = "SELECT * FROM train_classes WHERE class_id = ?";

        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {

            return new TrainClass(
                    rs.getInt("class_id"),
                    rs.getInt("train_id"),
                    rs.getString("class_code"),
                    rs.getString("class_name"),
                    rs.getBigDecimal("fare"),
                    rs.getInt("available_seats")
            );

        }, classId);
    }

    // Check Available Seats
    public boolean hasAvailableSeats(int classId, int requiredSeats) {

        String sql = """
                SELECT COUNT(*)
                FROM train_classes
                WHERE class_id = ?
                AND available_seats >= ?
                """;

        Integer count = jdbcTemplate.queryForObject(
                sql, Integer.class, classId, requiredSeats);

        return count != null && count > 0;
    }

    // Reduce Seats Safely
    public int reduceAvailableSeats(int classId, int seats) {

        String sql = """
                UPDATE train_classes
                SET available_seats = available_seats - ?
                WHERE class_id = ?
                AND available_seats >= ?
                """;

        return jdbcTemplate.update(sql, seats, classId, seats);
    }

    // Restore Seats
    public int restoreAvailableSeats(int classId, int seats) {

        String sql = """
                UPDATE train_classes
                SET available_seats = available_seats + ?
                WHERE class_id = ?
                """;

        return jdbcTemplate.update(sql, seats, classId);
    }

    // Lock Selected Train Class
    public TrainClass getClassByIdForUpdate(int classId) {

        String sql = """
                SELECT *
                FROM train_classes
                WHERE class_id = ?
                FOR UPDATE
                """;

        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {

            return new TrainClass(
                    rs.getInt("class_id"),
                    rs.getInt("train_id"),
                    rs.getString("class_code"),
                    rs.getString("class_name"),
                    rs.getBigDecimal("fare"),
                    rs.getInt("available_seats")
            );

        }, classId);
    }
}
