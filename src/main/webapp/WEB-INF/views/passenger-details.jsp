<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Passenger Details | RailBook</title>
    <link rel="stylesheet" href="/css/style.css">
</head>

<body>

<header>
    <h1>RailBook</h1>
    <p>Passenger Information</p>
</header>

<main>

    <h2>Enter Passenger Details</h2>


<section class="search-section">

    <h3>Selected Class Details</h3>

    <p>Class: ${selectedClass.className}</p>

    <p>Class Code: ${selectedClass.classCode}</p>

    <p>Fare: ₹${selectedClass.fare}</p>

    <p>Journey Date: ${journeyDate}</p>

</section>

<c:if test="${not empty errorMessage}">
    <div style="color: red; background: #ffe6e6;
                padding: 12px; margin: 15px 0;
                border-radius: 5px;">
        ${errorMessage}
    </div>
</c:if>
    <section class="search-section">


<form action="/save-passenger" method="post">

    <input type="hidden" name="journeyDate"
           value="${journeyDate}">

    <input type="hidden" name="classId"
           value="${selectedClass.classId}">

    <div id="passenger-container">

        <div class="passenger-card">
            <h3>Passenger 1</h3>

            <label>Passenger Name</label>
            <input type="text" name="passengerNames" required>

            <label>Age</label>
            <input type="number" name="ages"
                   min="1" max="120" required>

            <label>Gender</label>
            <select name="genders" required>
                <option value="">Select Gender</option>
                <option value="Male">Male</option>
                <option value="Female">Female</option>
                <option value="Other">Other</option>
            </select>

            <label>Berth Preference</label>
            <select name="berthPreferences" required>
                <option value="">Select Berth</option>
                <option value="Lower">Lower</option>
                <option value="Middle">Middle</option>
                <option value="Upper">Upper</option>
                <option value="Side Lower">Side Lower</option>
                <option value="Side Upper">Side Upper</option>
                <option value="No Preference">No Preference</option>
            </select>
        </div>

    </div>

    <button type="button" id="add-passenger">
        Add Another Passenger
    </button>

    <button type="submit">Continue Booking</button>

</form>

<script>

let passengerCount = 1;

document.getElementById("add-passenger")
    .addEventListener("click", function() {

        if (passengerCount >= 6) {
            alert("Maximum 6 passengers are allowed.");
            return;
        }

        passengerCount++;

        const container =
            document.getElementById("passenger-container");

        const card = document.createElement("div");

        card.className = "passenger-card";

        card.innerHTML = `
            <hr>
            <h3>Passenger ${passengerCount}</h3>

            <label>Passenger Name</label>
            <input type="text" name="passengerNames" required>

            <label>Age</label>
            <input type="number" name="ages"
                   min="1" max="120" required>

            <label>Gender</label>
            <select name="genders" required>
                <option value="">Select Gender</option>
                <option value="Male">Male</option>
                <option value="Female">Female</option>
                <option value="Other">Other</option>
            </select>

            <label>Berth Preference</label>
            <select name="berthPreferences" required>
                <option value="">Select Berth</option>
                <option value="Lower">Lower</option>
                <option value="Middle">Middle</option>
                <option value="Upper">Upper</option>
                <option value="Side Lower">Side Lower</option>
                <option value="Side Upper">Side Upper</option>
                <option value="No Preference">No Preference</option>
            </select>
        `;

        container.appendChild(card);

    });

</script>


    </section>

</main>

</body>
</html>
