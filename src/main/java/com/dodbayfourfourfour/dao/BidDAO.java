package com.dodbayfourfourfour.dao;

import java.util.List;

import com.dodbayfourfourfour.dao.GenericDAO;
import com.dodbayfourfourfour.domain.Bid;





public interface BidDAO extends GenericDAO<Bid, Integer> {
  
	List<Bid> findAll();
	






}


