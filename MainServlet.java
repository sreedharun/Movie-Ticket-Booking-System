package com.wipro.movie.servlets;
import java.io.IOException;
import java.util.List;

import com.wipro.movie.bean.MovieBookingBean;
import com.wipro.movie.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServlet;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet{
	
	public String addRecord(HttpServletRequest request) {
		MovieBookingBean mb=new MovieBookingBean();
		try {
			mb.setCustomerName(request.getParameter("customer_name"));
			mb.setMovieName(request.getParameter("movie_name"));
			mb.setShowTime(request.getParameter("show_time"));
			mb.setSeatNo(request.getParameter("seat_no"));
			mb.setTicketNo(request.getParameter("ticket_no"));
			mb.setRemarks(request.getParameter("remarks"));
			mb.setDate(java.sql.Date.valueOf(request.getParameter("booking_date")));
			return  Administrator.addRecord(mb);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return " ";
	}
	public MovieBookingBean	viewRecord(HttpServletRequest request) {
		return Administrator.viewRecord(request.getParameter("customer_name"), request.getParameter("show_time"));
	}
	public List<MovieBookingBean>	viewAllRecords(HttpServletRequest	request){
		return Administrator.viewAllRecords();
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		if("newRecord".equals(request.getParameter("operation"))) {
			String res = addRecord(request);
			if("FAIL".equals(res)) {
				RequestDispatcher rd1=request.getRequestDispatcher("error.html");
				rd1.forward(request, response);
			}else {
				RequestDispatcher rd2=request.getRequestDispatcher("success.html");
				rd2.forward(request, response);
			}
		}else if("viewRecord".equals(request.getParameter("operation"))) {
			MovieBookingBean res= viewRecord(request);
			if(res==null) {
				RequestDispatcher rd3=request.getRequestDispatcher("displayMovieBooking.jsp");
				rd3.forward(request, response);
			}else {
				request.setAttribute("fres", res);
				RequestDispatcher rd4=request.getRequestDispatcher("displayMovieBooking.jsp");
				rd4.forward(request, response);
			}
		}else if("viewAllRecords".equals(request.getParameter("operation"))){
			List<MovieBookingBean> res=viewAllRecords(request);
			if(res.isEmpty()) {
				RequestDispatcher rd5=request.getRequestDispatcher("displayAllMovieBookings.jsp");
				rd5.forward(request, response);
			}else {
				request.setAttribute("mbList", res);
				RequestDispatcher rd6=request.getRequestDispatcher("displayAllMovieBookings.jsp");
				rd6.forward(request, response);
			}
		}
		
	}

}
