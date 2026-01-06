package com.kartbayair444.dao;

import java.util.List;

import com.kartbayair444.dao.GenericDAO;
import com.kartbayair444.domain.Identification;





public interface IdentificationDAO extends GenericDAO<Identification, Integer> {
  
	List<Identification> findAll();
	






}


