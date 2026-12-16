
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Selected Class | RailBook</title>
    <link rel="stylesheet" href="/css/style.css">
</head>

<body>

<header>
    <h1>RailBook</h1>
    <p>Selected Train Class</p>
</header>

<main>

    <h2>Your Selected Class</h2>

    <section class="search-section">

        <h2>Class Details</h2>

        <p>Class Code: ${selectedClass.classCode}</p>

        <p>Class Name: ${selectedClass.className}</p>

        <p>Fare: ₹${selectedClass.fare}</p>

        <p>Available Seats: ${selectedClass.availableSeats}</p>

        <p>Train ID: ${selectedClass.trainId}</p>

        <p>Journey Date: ${journeyDate}</p>

        <br>
        <br><br>

       <a href="/passenger-details?classId=${selectedClass.classId}&journeyDate=${journeyDate}">
           <button type="button">Continue to Passenger Details</button>
       </a>
        <a href="/">Back to Home</a>

    </section>

</main>

</body>
</html>
