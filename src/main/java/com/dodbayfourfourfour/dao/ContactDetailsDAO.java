package com.dodbayfourfourfour.dao;

import java.util.List;

import com.dodbayfourfourfour.dao.GenericDAO;
import com.dodbayfourfourfour.domain.ContactDetails;





public interface ContactDetailsDAO extends GenericDAO<ContactDetails, Integer> {
  
	List<ContactDetails> findAll();
	






}


