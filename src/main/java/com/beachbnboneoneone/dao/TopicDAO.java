package com.beachbnboneoneone.dao;

import java.util.List;

import com.beachbnboneoneone.dao.GenericDAO;
import com.beachbnboneoneone.domain.Topic;





public interface TopicDAO extends GenericDAO<Topic, Integer> {
  
	List<Topic> findAll();
	






}


