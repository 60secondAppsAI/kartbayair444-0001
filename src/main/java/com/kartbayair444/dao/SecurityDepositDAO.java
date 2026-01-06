package com.kartbayair444.dao;

import java.util.List;

import com.kartbayair444.dao.GenericDAO;
import com.kartbayair444.domain.SecurityDeposit;





public interface SecurityDepositDAO extends GenericDAO<SecurityDeposit, Integer> {
  
	List<SecurityDeposit> findAll();
	






}


