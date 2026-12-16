
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Passenger Saved | RailBook</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>RailBook</h1>
    <p>Passenger Confirmation</p>
</header>

<main>
    <section class="search-section">
        <h2>Passenger Details</h2>

        <p>${message}</p>

        <p>Journey Date: ${journeyDate}</p>

        <p>Selected Class ID: ${classId}</p>

        <p>Booking ID: ${bookingId}</p>

        <br><br>
            <br><br>

            <a href="/booking-details?bookingId=${bookingId}">
                <button type="button">View Booking Details</button>
            </a>
        <a href="/">
            <button type="button">Back to Home</button>
        </a>
    </section>
</main>

</body>
</html>
