package com.kartbayair444.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.kartbayair444.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.kartbayair444.domain.ReservationRequest;
import com.kartbayair444.dto.ReservationRequestDTO;
import com.kartbayair444.dto.ReservationRequestSearchDTO;
import com.kartbayair444.dto.ReservationRequestPageDTO;
import com.kartbayair444.service.ReservationRequestService;
import com.kartbayair444.dto.common.RequestDTO;
import com.kartbayair444.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/reservationRequest")
@RestController
public class ReservationRequestController {

	private final static Logger logger = LoggerFactory.getLogger(ReservationRequestController.class);

	@Autowired
	ReservationRequestService reservationRequestService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ReservationRequest> getAll() {

		List<ReservationRequest> reservationRequests = reservationRequestService.findAll();
		
		return reservationRequests;	
	}

	@GetMapping(value = "/{reservationRequestId}")
	@ResponseBody
	public ReservationRequestDTO getReservationRequest(@PathVariable Integer reservationRequestId) {
		
		return (reservationRequestService.getReservationRequestDTOById(reservationRequestId));
	}

 	@RequestMapping(value = "/addReservationRequest", method = RequestMethod.POST)
	public ResponseEntity<?> addReservationRequest(@RequestBody ReservationRequestDTO reservationRequestDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = reservationRequestService.addReservationRequest(reservationRequestDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/reservationRequests")
	public ResponseEntity<ReservationRequestPageDTO> getReservationRequests(ReservationRequestSearchDTO reservationRequestSearchDTO) {
 
		return reservationRequestService.getReservationRequests(reservationRequestSearchDTO);
	}	

	@RequestMapping(value = "/updateReservationRequest", method = RequestMethod.POST)
	public ResponseEntity<?> updateReservationRequest(@RequestBody ReservationRequestDTO reservationRequestDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = reservationRequestService.updateReservationRequest(reservationRequestDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
