package com.kartbayair444.dao;

import java.util.List;

import com.kartbayair444.dao.GenericDAO;
import com.kartbayair444.domain.HouseRule;





public interface HouseRuleDAO extends GenericDAO<HouseRule, Integer> {
  
	List<HouseRule> findAll();
	






}


