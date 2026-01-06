package com.kartbayair444.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair444.domain.ReservationRequest;
import com.kartbayair444.dto.ReservationRequestDTO;
import com.kartbayair444.dto.ReservationRequestSearchDTO;
import com.kartbayair444.dto.ReservationRequestPageDTO;
import com.kartbayair444.dto.ReservationRequestConvertCriteriaDTO;
import com.kartbayair444.service.GenericService;
import com.kartbayair444.dto.common.RequestDTO;
import com.kartbayair444.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ReservationRequestService extends GenericService<ReservationRequest, Integer> {

	List<ReservationRequest> findAll();

	ResultDTO addReservationRequest(ReservationRequestDTO reservationRequestDTO, RequestDTO requestDTO);

	ResultDTO updateReservationRequest(ReservationRequestDTO reservationRequestDTO, RequestDTO requestDTO);

    Page<ReservationRequest> getAllReservationRequests(Pageable pageable);

    Page<ReservationRequest> getAllReservationRequests(Specification<ReservationRequest> spec, Pageable pageable);

	ResponseEntity<ReservationRequestPageDTO> getReservationRequests(ReservationRequestSearchDTO reservationRequestSearchDTO);
	
	List<ReservationRequestDTO> convertReservationRequestsToReservationRequestDTOs(List<ReservationRequest> reservationRequests, ReservationRequestConvertCriteriaDTO convertCriteria);

	ReservationRequestDTO getReservationRequestDTOById(Integer reservationRequestId);







}





