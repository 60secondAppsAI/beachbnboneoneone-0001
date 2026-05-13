package com.beachbnboneoneone.dao;

import java.util.List;

import com.beachbnboneoneone.dao.GenericDAO;
import com.beachbnboneoneone.domain.Host;





public interface HostDAO extends GenericDAO<Host, Integer> {
  
	List<Host> findAll();
	






}


