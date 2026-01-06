package com.kartbayair444.dao;

import java.util.List;

import com.kartbayair444.dao.GenericDAO;
import com.kartbayair444.domain.ReservationRequest;





public interface ReservationRequestDAO extends GenericDAO<ReservationRequest, Integer> {
  
	List<ReservationRequest> findAll();
	






}


