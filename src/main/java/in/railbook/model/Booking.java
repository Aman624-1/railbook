
package in.railbook.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

public class Booking {

    private int bookingId;
    private int classId;
    private LocalDate journeyDate;
    private String bookingStatus;
    private LocalDateTime bookingTime;
    private BigDecimal totalFare;

    public Booking() {
    }

    public Booking(int bookingId, int classId,
                   LocalDate journeyDate,
                   String bookingStatus,
                   LocalDateTime bookingTime) {

        this.bookingId = bookingId;
        this.classId = classId;
        this.journeyDate = journeyDate;
        this.bookingStatus = bookingStatus;
        this.bookingTime = bookingTime;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getClassId() {
        return classId;
    }

    public void setClassId(int classId) {
        this.classId = classId;
    }

    public LocalDate getJourneyDate() {
        return journeyDate;
    }

    public void setJourneyDate(LocalDate journeyDate) {
        this.journeyDate = journeyDate;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }

    public BigDecimal getTotalFare() {
        return totalFare;
    }

    public void setTotalFare(BigDecimal totalFare) {
        this.totalFare = totalFare;
    }
}
