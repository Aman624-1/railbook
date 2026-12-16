
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Available Trains | RailBook</title>

    <link rel="stylesheet" href="/css/style.css">
</head>

<body>

<header>
    <h1>RailBook</h1>
    <p>Available Trains</p>
</header>

<main>

    <h2>Train Search Results</h2>

    <p>From: ${source}</p>
    <p>To: ${destination}</p>
    <p>Journey Date: ${journeyDate}</p>


<table border="1" cellpadding="12" cellspacing="0"
       style="margin: 30px auto; background: white;">

    <tr>
        <th>Train Number</th>
        <th>Train Name</th>
        <th>Source</th>
        <th>Destination</th>
    </tr>

    <c:choose>

        <c:when test="${not empty trains}">

            <c:forEach var="train" items="${trains}">
                <tr>
                    <td>${train.trainNumber}</td>
                    <td>${train.trainName}</td>
                    <td>${train.source}</td>
                    <td>${train.destination}</td>
                </tr>

<tr>
    <td colspan="4">

        <table border="1" cellpadding="8"
               cellspacing="0" width="100%">

            <tr>
                <th>Class</th>
                <th>Class Name</th>
                <th>Fare</th>
                <th>Available Seats</th>
                <th>Action</th>
            </tr>

            <c:forEach var="cls"
                items="${requestScope['classes_'.concat(train.trainId)]}">

                <tr>
                    <td>${cls.classCode}</td>
                    <td>${cls.className}</td>
                    <td>₹${cls.fare}</td>
                    <td>${cls.availableSeats}</td>
                    <td>
                        <form action="/select-class" method="get">

                            <input type="hidden" name="trainId"
                                   value="${train.trainId}">

                            <input type="hidden" name="classId"
                                   value="${cls.classId}">

                            <input type="hidden" name="journeyDate"
                                          value="${journeyDate}">

                            <button type="submit">Select Class</button>

                        </form>
                    </td>
                </tr>

            </c:forEach>

        </table>

    </td>
</tr>

            </c:forEach>

        </c:when>

        <c:otherwise>
            <tr>
                <td colspan="4">
                    Sorry! No trains found for this route.
                </td>
            </tr>
        </c:otherwise>

    </c:choose>

</table>


    <a href="/">Back to Home</a>

</main>

</body>
</html>
