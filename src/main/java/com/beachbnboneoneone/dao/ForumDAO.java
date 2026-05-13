package com.beachbnboneoneone.dao;

import java.util.List;

import com.beachbnboneoneone.dao.GenericDAO;
import com.beachbnboneoneone.domain.Forum;





public interface ForumDAO extends GenericDAO<Forum, Integer> {
  
	List<Forum> findAll();
	






}


