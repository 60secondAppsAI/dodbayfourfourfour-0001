package com.dodbayfourfourfour.dao;

import java.util.List;

import com.dodbayfourfourfour.dao.GenericDAO;
import com.dodbayfourfourfour.domain.Bookmark;





public interface BookmarkDAO extends GenericDAO<Bookmark, Integer> {
  
	List<Bookmark> findAll();
	






}


