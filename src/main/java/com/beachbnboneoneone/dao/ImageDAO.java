package com.beachbnboneoneone.dao;

import java.util.List;

import com.beachbnboneoneone.dao.GenericDAO;
import com.beachbnboneoneone.domain.Image;





public interface ImageDAO extends GenericDAO<Image, Integer> {
  
	List<Image> findAll();
	






}


