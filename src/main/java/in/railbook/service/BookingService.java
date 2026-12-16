
package in.railbook.service;

import java.util.Map;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import in.railbook.model.TrainClass;
import in.railbook.model.Booking;
import in.railbook.model.Passenger;
import in.railbook.repository.BookingRepository;
import in.railbook.repository.PassengerRepository;
import in.railbook.repository.TrainClassRepository;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final PassengerRepository passengerRepository;
    private final TrainClassRepository trainClassRepository;

    public BookingService(
            BookingRepository bookingRepository,
            PassengerRepository passengerRepository,
            TrainClassRepository trainClassRepository) {

        this.bookingRepository = bookingRepository;
        this.passengerRepository = passengerRepository;
        this.trainClassRepository = trainClassRepository;
    }

    public int saveBooking(Booking booking) {
        return bookingRepository.saveBooking(booking);
    }


    @Transactional
    public int saveBookingWithPassengers(
            Booking booking, List<Passenger> passengers) {

        // Lock selected train class row
        TrainClass selectedClass =
                trainClassRepository.getClassByIdForUpdate(
                        booking.getClassId());

// Check available seats
        if (selectedClass.getAvailableSeats() < passengers.size()) {
            throw new IllegalStateException(
                    "Not enough seats available for this booking.");
        }

// Reduce available seats
        int seatsUpdated = trainClassRepository.reduceAvailableSeats(
                booking.getClassId(), passengers.size());

        if (seatsUpdated == 0) {
            throw new IllegalStateException(
                    "Not enough seats available for this booking.");
        }

        if (seatsUpdated == 0) {
            throw new IllegalStateException(
                    "Not enough seats available for this booking.");
        }

         int bookingId = bookingRepository.saveBooking(booking);

        for (Passenger passenger : passengers) {

            passenger.setBookingId(bookingId);

            passengerRepository.savePassenger(passenger);
        }

        return bookingId;
    }

    public Map<String, Object> getBookingDetails(int bookingId) {
        return bookingRepository.getBookingDetails(bookingId);
    }

    public List<Passenger> getPassengersByBookingId(int bookingId) {
        return bookingRepository.getPassengersByBookingId(bookingId);
    }

    public int updateBookingStatus(int bookingId, String status) {
        return bookingRepository.updateBookingStatus(bookingId, status);
    }

    @Transactional
    public int cancelBooking(int bookingId) {

        // Get booking details
        Map<String, Object> booking =
                bookingRepository.getBookingDetails(bookingId);

        int classId = ((Number) booking.get("class_id")).intValue();

        // Count passengers in this booking
        int passengerCount =
                bookingRepository.getPassengersByBookingId(bookingId).size();

        // Cancel booking
        int cancelled = bookingRepository.cancelBooking(bookingId);

        // Restore seats only if cancellation was successful
        if (cancelled == 1) {

            trainClassRepository.restoreAvailableSeats(
                    classId, passengerCount);
        }

        return cancelled;
    }}
