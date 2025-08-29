package com.dodbayfourfourfour.dao;

import java.util.List;

import com.dodbayfourfourfour.dao.GenericDAO;
import com.dodbayfourfourfour.domain.Notification;





public interface NotificationDAO extends GenericDAO<Notification, Integer> {
  
	List<Notification> findAll();
	






}


