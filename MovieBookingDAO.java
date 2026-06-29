package com.wipro.movie.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

import com.wipro.movie.bean.MovieBookingBean;
import com.wipro.movie.util.DBUtil;

public class MovieBookingDAO {
	public static String createRecord(MovieBookingBean movieBean) {
		try {
			Connection con=DBUtil.getDBConnection();
			PreparedStatement ps=con.prepareStatement("insert into MOVIEBOOK_TB values(?,?,?,?,?,?,?,?)");
			ps.setString(1, movieBean.getRecordId());
			ps.setString(2, movieBean.getCustomerName());
			ps.setString(3, movieBean.getMovieName());
			ps.setString(4, movieBean.getShowTime());
			ps.setString(5, movieBean.getSeatNo());
			ps.setString(6, movieBean.getTicketNo());
			ps.setString(7, movieBean.getRemarks());
			ps.setDate(8, movieBean.getDate());
			int res=ps.executeUpdate();
			if(res==1) {
				return movieBean.getRecordId();
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "FAIL";
	}
	public static MovieBookingBean	fetchRecord(String customerName, String showTime) {
		MovieBookingBean mb=new MovieBookingBean();
		try {
			Connection con=DBUtil.getDBConnection();
			PreparedStatement ps=con.prepareStatement("Select * from MOVIEBOOK_TB where customer_name=? and show_time=?");
			ps.setString(1, customerName);
			ps.setString(2, showTime);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				mb.setRecordId(rs.getString("record_id"));
				mb.setCustomerName(rs.getString("customer_name"));
				mb.setMovieName(rs.getString("movie_name"));
				mb.setShowTime(rs.getString("show_time"));
				mb.setSeatNo(rs.getString("seat_no"));
				mb.setTicketNo(rs.getString("ticket_no"));
				mb.setRemarks(rs.getString("remarks"));
				mb.setDate(rs.getDate("date_booking"));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return mb;
	}
	public static String generateRecordID(String customerName,Date date) {
		DateFormat format=new SimpleDateFormat("yyyyMMdd");
		String temp =format.format(date);
		String id=temp +customerName.substring(0,2).toUpperCase();
		try {
			Connection con=DBUtil.getDBConnection();
			PreparedStatement ps=con.prepareStatement("Select MOVIEBOOK_SEQ.nextval from dual");
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				id +=rs.getString(1);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return id;
	}
	public static boolean	recordExists(String	customerName,String showTime) {
		try {
			Connection con=DBUtil.getDBConnection();
			PreparedStatement ps=con.prepareStatement("select * from MOVIEBOOK_TB where customer_name=? and show_time=?");
			ps.setString(1, customerName);
			ps.setString(2, showTime);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				return true;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	public	static List<MovieBookingBean>	fetchAllRecords(){
		List<MovieBookingBean> mbList=new ArrayList<MovieBookingBean>();
		try {
			Connection con=DBUtil.getDBConnection();
			PreparedStatement ps=con.prepareStatement("select * from MOVIEBOOK_TB");
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				MovieBookingBean mbl=new MovieBookingBean();
				mbl.setRecordId(rs.getString("record_id"));
				mbl.setCustomerName(rs.getString("customer_name"));
				mbl.setMovieName(rs.getString("movie_name"));
				mbl.setShowTime(rs.getString("show_time"));
				mbl.setSeatNo(rs.getString("seat_no"));
				mbl.setTicketNo(rs.getString("ticket_no"));
				mbl.setRemarks(rs.getString("remarks"));
				mbl.setDate(rs.getDate("date_booking"));
				mbList.add(mbl);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return mbList;
	}
	
}
