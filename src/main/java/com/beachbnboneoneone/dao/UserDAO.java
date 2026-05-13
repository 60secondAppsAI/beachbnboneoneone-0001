package com.beachbnboneoneone.dao;

import java.util.List;

import com.beachbnboneoneone.dao.GenericDAO;
import com.beachbnboneoneone.domain.User;

import java.util.Optional;




public interface UserDAO extends GenericDAO<User, Integer> {
  
	List<User> findAll();
	






}


