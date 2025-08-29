package com.dodbayfourfourfour.dao;

import java.util.List;

import com.dodbayfourfourfour.dao.GenericDAO;
import com.dodbayfourfourfour.domain.Security;





public interface SecurityDAO extends GenericDAO<Security, Integer> {
  
	List<Security> findAll();
	






}


