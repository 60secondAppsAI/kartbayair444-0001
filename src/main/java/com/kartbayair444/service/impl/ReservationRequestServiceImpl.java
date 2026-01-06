package com.kartbayair444.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.kartbayair444.dao.GenericDAO;
import com.kartbayair444.service.GenericService;
import com.kartbayair444.service.impl.GenericServiceImpl;
import com.kartbayair444.dao.ReservationRequestDAO;
import com.kartbayair444.domain.ReservationRequest;
import com.kartbayair444.dto.ReservationRequestDTO;
import com.kartbayair444.dto.ReservationRequestSearchDTO;
import com.kartbayair444.dto.ReservationRequestPageDTO;
import com.kartbayair444.dto.ReservationRequestConvertCriteriaDTO;
import com.kartbayair444.dto.common.RequestDTO;
import com.kartbayair444.dto.common.ResultDTO;
import com.kartbayair444.service.ReservationRequestService;
import com.kartbayair444.util.ControllerUtils;





@Service
public class ReservationRequestServiceImpl extends GenericServiceImpl<ReservationRequest, Integer> implements ReservationRequestService {

    private final static Logger logger = LoggerFactory.getLogger(ReservationRequestServiceImpl.class);

	@Autowired
	ReservationRequestDAO reservationRequestDao;

	


	@Override
	public GenericDAO<ReservationRequest, Integer> getDAO() {
		return (GenericDAO<ReservationRequest, Integer>) reservationRequestDao;
	}
	
	public List<ReservationRequest> findAll () {
		List<ReservationRequest> reservationRequests = reservationRequestDao.findAll();
		
		return reservationRequests;	
		
	}

	public ResultDTO addReservationRequest(ReservationRequestDTO reservationRequestDTO, RequestDTO requestDTO) {

		ReservationRequest reservationRequest = new ReservationRequest();

		reservationRequest.setReservationRequestId(reservationRequestDTO.getReservationRequestId());


		reservationRequest.setRequestDate(reservationRequestDTO.getRequestDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		reservationRequest = reservationRequestDao.save(reservationRequest);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ReservationRequest> getAllReservationRequests(Pageable pageable) {
		return reservationRequestDao.findAll(pageable);
	}

	public Page<ReservationRequest> getAllReservationRequests(Specification<ReservationRequest> spec, Pageable pageable) {
		return reservationRequestDao.findAll(spec, pageable);
	}

	public ResponseEntity<ReservationRequestPageDTO> getReservationRequests(ReservationRequestSearchDTO reservationRequestSearchDTO) {
	
			Integer reservationRequestId = reservationRequestSearchDTO.getReservationRequestId(); 
   			String sortBy = reservationRequestSearchDTO.getSortBy();
			String sortOrder = reservationRequestSearchDTO.getSortOrder();
			String searchQuery = reservationRequestSearchDTO.getSearchQuery();
			Integer page = reservationRequestSearchDTO.getPage();
			Integer size = reservationRequestSearchDTO.getSize();

	        Specification<ReservationRequest> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, reservationRequestId, "reservationRequestId"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<ReservationRequest> reservationRequests = this.getAllReservationRequests(spec, pageable);
		
		//System.out.println(String.valueOf(reservationRequests.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(reservationRequests.getTotalPages()));
		
		List<ReservationRequest> reservationRequestsList = reservationRequests.getContent();
		
		ReservationRequestConvertCriteriaDTO convertCriteria = new ReservationRequestConvertCriteriaDTO();
		List<ReservationRequestDTO> reservationRequestDTOs = this.convertReservationRequestsToReservationRequestDTOs(reservationRequestsList,convertCriteria);
		
		ReservationRequestPageDTO reservationRequestPageDTO = new ReservationRequestPageDTO();
		reservationRequestPageDTO.setReservationRequests(reservationRequestDTOs);
		reservationRequestPageDTO.setTotalElements(reservationRequests.getTotalElements());
		return ResponseEntity.ok(reservationRequestPageDTO);
	}

	public List<ReservationRequestDTO> convertReservationRequestsToReservationRequestDTOs(List<ReservationRequest> reservationRequests, ReservationRequestConvertCriteriaDTO convertCriteria) {
		
		List<ReservationRequestDTO> reservationRequestDTOs = new ArrayList<ReservationRequestDTO>();
		
		for (ReservationRequest reservationRequest : reservationRequests) {
			reservationRequestDTOs.add(convertReservationRequestToReservationRequestDTO(reservationRequest,convertCriteria));
		}
		
		return reservationRequestDTOs;

	}
	
	public ReservationRequestDTO convertReservationRequestToReservationRequestDTO(ReservationRequest reservationRequest, ReservationRequestConvertCriteriaDTO convertCriteria) {
		
		ReservationRequestDTO reservationRequestDTO = new ReservationRequestDTO();
		
		reservationRequestDTO.setReservationRequestId(reservationRequest.getReservationRequestId());

	
		reservationRequestDTO.setRequestDate(reservationRequest.getRequestDate());

	

		
		return reservationRequestDTO;
	}

	public ResultDTO updateReservationRequest(ReservationRequestDTO reservationRequestDTO, RequestDTO requestDTO) {
		
		ReservationRequest reservationRequest = reservationRequestDao.getById(reservationRequestDTO.getReservationRequestId());

		reservationRequest.setReservationRequestId(ControllerUtils.setValue(reservationRequest.getReservationRequestId(), reservationRequestDTO.getReservationRequestId()));

		reservationRequest.setRequestDate(ControllerUtils.setValue(reservationRequest.getRequestDate(), reservationRequestDTO.getRequestDate()));



        reservationRequest = reservationRequestDao.save(reservationRequest);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ReservationRequestDTO getReservationRequestDTOById(Integer reservationRequestId) {
	
		ReservationRequest reservationRequest = reservationRequestDao.getById(reservationRequestId);
			
		
		ReservationRequestConvertCriteriaDTO convertCriteria = new ReservationRequestConvertCriteriaDTO();
		return(this.convertReservationRequestToReservationRequestDTO(reservationRequest,convertCriteria));
	}







}
