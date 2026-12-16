
package in.railbook.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.railbook.model.Booking;
import in.railbook.model.Passenger;
import in.railbook.model.Train;
import in.railbook.model.TrainClass;
import in.railbook.service.BookingService;
import in.railbook.service.TrainClassService;
import in.railbook.service.TrainService;

@Controller
public class TrainController {

    private final TrainService trainService;
    private final TrainClassService trainClassService;
    private final BookingService bookingService;

    public TrainController(
            TrainService trainService,
            TrainClassService trainClassService,
            BookingService bookingService) {

        this.trainService = trainService;
        this.trainClassService = trainClassService;
        this.bookingService = bookingService;
    }

    // Search Trains
    @GetMapping("/search-trains")
    public String searchTrains(
            @RequestParam("source") String source,
            @RequestParam("destination") String destination,
            @RequestParam("journeyDate") String journeyDate,
            Model model) {

        List<Train> trains =
                trainService.searchTrains(source, destination);

        model.addAttribute("trains", trains);
        model.addAttribute("source", source);
        model.addAttribute("destination", destination);
        model.addAttribute("journeyDate", journeyDate);

        for (Train train : trains) {

            List<TrainClass> classes =
                    trainClassService.getClassesByTrainId(
                            train.getTrainId());

            model.addAttribute(
                    "classes_" + train.getTrainId(), classes);
        }

        return "trains";
    }

    // Select Train Class
    @GetMapping("/select-class")
    public String selectClass(
            @RequestParam("classId") int classId,
            @RequestParam("journeyDate") String journeyDate,
            Model model) {

        TrainClass selectedClass =
                trainClassService.getClassById(classId);

        model.addAttribute("selectedClass", selectedClass);
        model.addAttribute("journeyDate", journeyDate);

        return "selected-class";
    }

    // Passenger Details
    @GetMapping("/passenger-details")
    public String passengerDetails(
            @RequestParam("classId") int classId,
            @RequestParam("journeyDate") String journeyDate,
            Model model) {

        TrainClass selectedClass =
                trainClassService.getClassById(classId);

        model.addAttribute("selectedClass", selectedClass);
        model.addAttribute("journeyDate", journeyDate);

        return "passenger-details";
    }

    // Save Multiple Passengers and Create Booking
    @PostMapping("/save-passenger")
    public String savePassenger(
            @RequestParam("passengerNames") List<String> passengerNames,
            @RequestParam("ages") List<Integer> ages,
            @RequestParam("genders") List<String> genders,
            @RequestParam("berthPreferences") List<String> berthPreferences,
            @RequestParam("journeyDate") String journeyDate,
            @RequestParam("classId") int classId,
            Model model) {

        TrainClass selectedClass =
                trainClassService.getClassById(classId);

        Booking booking = new Booking();
        booking.setClassId(classId);
        booking.setJourneyDate(LocalDate.parse(journeyDate));

        BigDecimal totalFare = selectedClass.getFare()
                .multiply(BigDecimal.valueOf(passengerNames.size()));

        booking.setTotalFare(totalFare);

        List<Passenger> passengers = new ArrayList<>();

        for (int i = 0; i < passengerNames.size(); i++) {

            Passenger passenger = new Passenger();

            passenger.setPassengerName(passengerNames.get(i));
            passenger.setAge(ages.get(i));
            passenger.setGender(genders.get(i));
            passenger.setBerthPreference(
                    berthPreferences.get(i));

            passengers.add(passenger);
        }

        try {

            int bookingId =
                    bookingService.saveBookingWithPassengers(
                            booking, passengers);

            model.addAttribute("journeyDate", journeyDate);
            model.addAttribute("classId", classId);
            model.addAttribute("bookingId", bookingId);

            model.addAttribute("message",
                    "Booking created and all passenger details saved successfully!");

            return "passenger-success";

        } catch (IllegalStateException e) {

            model.addAttribute("selectedClass", selectedClass);
            model.addAttribute("journeyDate", journeyDate);

            model.addAttribute("errorMessage",
                    "Sorry! Not enough seats available for all passengers.");

            return "passenger-details";
        }
    }

    // Booking Details
    @GetMapping("/booking-details")
    public String bookingDetails(
            @RequestParam("bookingId") int bookingId,
            Model model) {

        Map<String, Object> booking =
                bookingService.getBookingDetails(bookingId);

        List<Passenger> passengers =
                bookingService.getPassengersByBookingId(bookingId);

        model.addAttribute("booking", booking);
        model.addAttribute("passengers", passengers);

        return "booking-details";
    }

    // Confirm Booking
    @PostMapping("/confirm-booking")
    public String confirmBooking(
            @RequestParam("bookingId") int bookingId) {

        bookingService.updateBookingStatus(
                bookingId, "CONFIRMED");

        return "redirect:/booking-details?bookingId=" + bookingId;
    }

    // Cancel Booking
    @PostMapping("/cancel-booking")
    public String cancelBooking(
            @RequestParam("bookingId") int bookingId) {

        bookingService.cancelBooking(bookingId);

        return "redirect:/booking-details?bookingId=" + bookingId;
    }
}
