package com.beachbnboneoneone.dao;

import java.util.List;

import com.beachbnboneoneone.dao.GenericDAO;
import com.beachbnboneoneone.domain.PropertyType;





public interface PropertyTypeDAO extends GenericDAO<PropertyType, Integer> {
  
	List<PropertyType> findAll();
	






}


