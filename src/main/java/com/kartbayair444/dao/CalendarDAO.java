package com.kartbayair444.dao;

import java.util.List;

import com.kartbayair444.dao.GenericDAO;
import com.kartbayair444.domain.Calendar;





public interface CalendarDAO extends GenericDAO<Calendar, Integer> {
  
	List<Calendar> findAll();
	






}


