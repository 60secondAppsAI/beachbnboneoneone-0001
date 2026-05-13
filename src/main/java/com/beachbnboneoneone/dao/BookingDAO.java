package com.beachbnboneoneone.dao;

import java.util.List;

import com.beachbnboneoneone.dao.GenericDAO;
import com.beachbnboneoneone.domain.Booking;





public interface BookingDAO extends GenericDAO<Booking, Integer> {
  
	List<Booking> findAll();
	






}


