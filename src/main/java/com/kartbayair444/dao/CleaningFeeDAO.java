package com.kartbayair444.dao;

import java.util.List;

import com.kartbayair444.dao.GenericDAO;
import com.kartbayair444.domain.CleaningFee;





public interface CleaningFeeDAO extends GenericDAO<CleaningFee, Integer> {
  
	List<CleaningFee> findAll();
	






}


