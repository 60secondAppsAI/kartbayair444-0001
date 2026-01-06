package com.kartbayair444.dao;

import java.util.List;

import com.kartbayair444.dao.GenericDAO;
import com.kartbayair444.domain.CancellationPolicy;





public interface CancellationPolicyDAO extends GenericDAO<CancellationPolicy, Integer> {
  
	List<CancellationPolicy> findAll();
	






}


