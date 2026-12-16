<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Booking Details | RailBook</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>RailBook</h1>
    <p>Your Booking Details</p>
</header>

<main>

    <section class="search-section">

        <h2>Booking Information</h2>

        <p>Booking ID: ${booking.booking_id}</p>
        <p>Journey Date: ${booking.journey_date}</p>
        <p>Booking Status: ${booking.booking_status}</p>

<c:if test="${booking.booking_status eq 'PENDING'}">

    <form action="/confirm-booking" method="post">

        <input type="hidden" name="bookingId"
               value="${booking.booking_id}">

        <button type="submit">Confirm Booking</button>

    </form>

</c:if>

<c:if test="${booking.booking_status eq 'CONFIRMED'}">
    <p>Your booking is confirmed!</p>
</c:if>

<c:if test="${booking.booking_status eq 'PENDING'
          or booking.booking_status eq 'CONFIRMED'}">

    <form action="/cancel-booking" method="post">

        <input type="hidden" name="bookingId"
               value="${booking.booking_id}">

        <button type="submit">Cancel Booking</button>

    </form>

</c:if>

<c:if test="${booking.booking_status eq 'CANCELLED'}">
    <p>Your booking has been cancelled.</p>
</c:if>

        <br>

        <h2>Train Information</h2>

        <p>Train Number: ${booking.train_number}</p>
        <p>Train Name: ${booking.train_name}</p>
        <p>Source: ${booking.source}</p>
        <p>Destination: ${booking.destination}</p>

        <br>

        <h2>Class Information</h2>

        <p>Class Code: ${booking.class_code}</p>
        <p>Class Name: ${booking.class_name}</p>
       <p>Fare Per Passenger: ₹${booking.fare}</p>

       <p>Total Booking Fare: ₹${booking.total_fare}</p>

        <br><br>

<br>

<h2>Passenger Information</h2>

<table border="1" cellpadding="12"
       cellspacing="0" width="100%"
       style="background: white;">

    <tr>
        <th>Passenger Name</th>
        <th>Age</th>
        <th>Gender</th>
        <th>Berth Preference</th>
    </tr>

    <c:forEach var="passenger" items="${passengers}">
        <tr>
            <td>${passenger.passengerName}</td>
            <td>${passenger.age}</td>
            <td>${passenger.gender}</td>
            <td>${passenger.berthPreference}</td>
        </tr>
    </c:forEach>

</table>


        <a href="/">
            <button type="button">Back to Home</button>
        </a>

    </section>

</main>

</body>
</html>
