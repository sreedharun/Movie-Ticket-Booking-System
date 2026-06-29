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
<h1>View Booking</h1>
Customer name:<input type="text" name="customer_name"><br>
Show time:<select name="show_time">
	<option value="9:30">9:30</option>
	<option value="1:30">1:30</option>
	<option value="18:30">18:30</option>
	<option value="22:30">22:30</option>
	</select><br>
<input type="hidden" name="operation" value="viewRecord">	
<button type="submit">View Booking</button>
</form>
</body>
</html>