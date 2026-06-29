<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="MainServlet" method="post">
<h2>Add movie Booking</h2>
Name:<input type="text" name="customer_name"><br>
Movie name:<input type="text" name="movie_name"><br>
Show Time:<select name="show_time">
	<option value="9:30">9:30</option>
	<option value="1:30">1:30</option>
	<option value="18:30">18:30</option>
	<option value="22:30">22:30</option>
	</select><br>
Date:<input type="date" name="booking_date"><br>
Seat no:<input type="text" name="seat_no"><br>
Ticket no:<input type="text" name="ticket_no"><br>
Remarks<input type="text" name="remarks"><br>
<input type="hidden" name="operation" value="newRecord">
<input type="submit" value="Add Booking">
</form>
</body>
</html>