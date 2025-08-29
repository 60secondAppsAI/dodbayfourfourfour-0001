package com.dodbayfourfourfour.dao;

import java.util.List;

import com.dodbayfourfourfour.dao.GenericDAO;
import com.dodbayfourfourfour.domain.DeliveryOptions;





public interface DeliveryOptionsDAO extends GenericDAO<DeliveryOptions, Integer> {
  
	List<DeliveryOptions> findAll();
	






}


