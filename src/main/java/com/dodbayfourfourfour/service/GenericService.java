package com.dodbayfourfourfour.service;

import com.dodbayfourfourfour.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}