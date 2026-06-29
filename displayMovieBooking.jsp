<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.wipro.movie.bean.MovieBookingBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
    MovieBookingBean wb = (MovieBookingBean) request.getAttribute("fres");
	if (wb == null) {
	%>
	<p>No matching records exists! Please try again!</p>
	<%
	} else {
	%>
	<table border="1">
		<thead>
			<tr>
				<th>record ID</th>
				<th>customerName</th>
				<th>movieName</th>
				<th>showTime</th>
				<th>date</th>
				<th>seatNo</th>
				<th>ticketNo</th>
				<th>remarks</th>
			</tr>
		</thead>
		<tbody>
			<tr>
				<td><%=wb.getRecordId()%></td>
				<td><%=wb.getCustomerName()%></td>
				<td><%=wb.getMovieName()%></td>
				<td><%=wb.getShowTime()%></td>
				<td><%=wb.getDate()%></td>
				<td><%=wb.getSeatNo()%></td>
				<td><%=wb.getTicketNo()%></td>
				<td><%=wb.getRemarks()%></td>
			</tr>
		</tbody>
	</table>
	<%
	}
	%>
</body>
</html>