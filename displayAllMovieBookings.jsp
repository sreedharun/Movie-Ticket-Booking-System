<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.wipro.movie.bean.MovieBookingBean"%>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
	ArrayList<MovieBookingBean> arr = (ArrayList<MovieBookingBean>) request.getAttribute("mbList");
	if (arr == null) {
	%>
	<p>No records available!!</p>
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
			<%
			for (MovieBookingBean item : arr) {
			%>
			<tr>
				<td><%=item.getRecordId()%></td>
				<td><%=item.getCustomerName()%></td>
				<td><%=item.getMovieName()%></td>
				<td><%=item.getShowTime()%></td>
				<td><%=item.getDate()%></td>
				<td><%=item.getSeatNo()%></td>
				<td><%=item.getTicketNo()%></td>
				<td><%=item.getRemarks()%></td>
			</tr>
			<%
			}
			%>
		</tbody>
	</table>
	<%
	}
	%>
</body>
</html>