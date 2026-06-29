package com.wipro.movie.service;
import com.wipro.movie.bean.*;
import com.wipro.movie.util.*;
import com.wipro.movie.dao.*;
import java.util.*;

public class Administrator {
	public static String	addRecord(MovieBookingBean	movieBean) throws InvalidInputException{
		String res;
		if(movieBean.getCustomerName().isEmpty() || movieBean.getShowTime().isEmpty()) {
			throw new InvalidInputException();
		}else if(movieBean.getCustomerName().length()<2) {
			return "INVALID CUSTOMER NAME";
		}else if(movieBean.getShowTime().isEmpty() || movieBean.getDate().compareTo(new java.util.Date()) <= 0) {
			return "INVALID SHOW TIME";
		}else if(MovieBookingDAO.recordExists(movieBean.getCustomerName(),movieBean.getShowTime())) {
			return "ALREADY EXISTS";
		}else {
			String id=MovieBookingDAO.generateRecordID(movieBean.getCustomerName(), movieBean.getDate());
			movieBean.setRecordId(id);
			res=MovieBookingDAO.createRecord(movieBean);
		}
		return res;
	}
	public static MovieBookingBean	viewRecord(String customerName,String showTime) {
		return MovieBookingDAO.fetchRecord(customerName, showTime);
	}
	public static List<MovieBookingBean> viewAllRecords(){
		return MovieBookingDAO.fetchAllRecords();
	}
}
