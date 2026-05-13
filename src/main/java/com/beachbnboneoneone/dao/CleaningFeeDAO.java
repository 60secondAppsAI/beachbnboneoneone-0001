package com.beachbnboneoneone.dao;

import java.util.List;

import com.beachbnboneoneone.dao.GenericDAO;
import com.beachbnboneoneone.domain.CleaningFee;





public interface CleaningFeeDAO extends GenericDAO<CleaningFee, Integer> {
  
	List<CleaningFee> findAll();
	






}


