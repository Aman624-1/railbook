
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <link rel="stylesheet" href="/css/style.css">
    <meta charset="UTF-8">
    <title>RailBook | Home</title>
</head>
<body>
<header>
    <h1>RailBook</h1>
    <p>Your Journey, Our Responsibility</p>
</header>

<main>
    <h2>Welcome to RailBook</h2>
    <p>Book your train tickets easily and comfortably.</p>

<section class="search-section">

    <h2>Search Trains</h2>

    <form action="/search-trains" method="get">

        <div class="form-group">
            <label>From</label>
            <input type="text" name="source"
                   placeholder="Enter source station" required>
        </div>

        <div class="form-group">
            <label>To</label>
            <input type="text" name="destination"
                   placeholder="Enter destination station" required>
        </div>

        <div class="form-group">
            <label>Journey Date</label>
            <input type="date" name="journeyDate" required>
        </div>

        <button type="submit">Search Trains</button>

    </form>

</section>

</main>
</body>
</html>
