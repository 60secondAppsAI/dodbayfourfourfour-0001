package com.dodbayfourfourfour.dao;

import java.util.List;

import com.dodbayfourfourfour.dao.GenericDAO;
import com.dodbayfourfourfour.domain.OrderHistory;





public interface OrderHistoryDAO extends GenericDAO<OrderHistory, Integer> {
  
	List<OrderHistory> findAll();
	






}


