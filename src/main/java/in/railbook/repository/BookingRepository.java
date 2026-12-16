
package in.railbook.repository;

import java.sql.Date;
import java.sql.Statement;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import in.railbook.model.Booking;
import java.util.List;
import in.railbook.model.Passenger;
import in.railbook.model.Train;
import in.railbook.model.TrainClass;
import java.util.Map;
import java.util.HashMap;

@Repository
public class BookingRepository {

    private final JdbcTemplate jdbcTemplate;

    public BookingRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int saveBooking(Booking booking) {

        String sql = "INSERT INTO bookings "
                + "(class_id, journey_date, booking_status, total_fare) "
                + "VALUES (?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {

            var ps = connection.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, booking.getClassId());
            ps.setDate(2, Date.valueOf(booking.getJourneyDate()));
            ps.setString(3, "PENDING");
            ps.setBigDecimal(4, booking.getTotalFare());

            return ps;

        }, keyHolder);

        return keyHolder.getKey().intValue();
    }

    public Map<String, Object> getBookingDetails(int bookingId) {

        String sql = """
            SELECT
                b.booking_id,
                b.class_id,
                b.journey_date,
                b.booking_status,
                b.total_fare,
                t.train_number,
                t.train_name,
                t.source,
                t.destination,
                tc.class_code,
                tc.class_name,
                tc.fare
            FROM bookings b
            JOIN train_classes tc
                ON b.class_id = tc.class_id
            JOIN trains t
                ON tc.train_id = t.train_id
            WHERE b.booking_id = ?
            """;

        return jdbcTemplate.queryForMap(sql, bookingId);
    }

    public List<Passenger> getPassengersByBookingId(int bookingId) {

        String sql = "SELECT * FROM passengers WHERE booking_id = ?";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            Passenger passenger = new Passenger();

            passenger.setPassengerId(rs.getInt("passenger_id"));
            passenger.setBookingId(rs.getInt("booking_id"));
            passenger.setPassengerName(rs.getString("passenger_name"));
            passenger.setAge(rs.getInt("age"));
            passenger.setGender(rs.getString("gender"));
            passenger.setBerthPreference(rs.getString("berth_preference"));

            return passenger;

        }, bookingId);
    }



    public int updateBookingStatus(int bookingId, String status) {

        String sql = "UPDATE bookings "
                + "SET booking_status = ? "
                + "WHERE booking_id = ? "
                + "AND booking_status = 'PENDING'";

        return jdbcTemplate.update(sql, status, bookingId);
    }



    public int cancelBooking(int bookingId) {

        String sql = "UPDATE bookings "
                + "SET booking_status = 'CANCELLED' "
                + "WHERE booking_id = ? "
                + "AND booking_status IN ('PENDING', 'CONFIRMED')";

        return jdbcTemplate.update(sql, bookingId);
    }


}
