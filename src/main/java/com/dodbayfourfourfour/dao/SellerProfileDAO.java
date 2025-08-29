package com.dodbayfourfourfour.dao;

import java.util.List;

import com.dodbayfourfourfour.dao.GenericDAO;
import com.dodbayfourfourfour.domain.SellerProfile;





public interface SellerProfileDAO extends GenericDAO<SellerProfile, Integer> {
  
	List<SellerProfile> findAll();
	






}


