package com.kartbayair444.dao;

import java.util.List;

import com.kartbayair444.dao.GenericDAO;
import com.kartbayair444.domain.Photo;





public interface PhotoDAO extends GenericDAO<Photo, Integer> {
  
	List<Photo> findAll();
	






}


