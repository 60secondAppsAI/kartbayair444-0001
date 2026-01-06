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

import com.kartbayair444.domain.Identification;
import com.kartbayair444.dto.IdentificationDTO;
import com.kartbayair444.dto.IdentificationSearchDTO;
import com.kartbayair444.dto.IdentificationPageDTO;
import com.kartbayair444.service.IdentificationService;
import com.kartbayair444.dto.common.RequestDTO;
import com.kartbayair444.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/identification")
@RestController
public class IdentificationController {

	private final static Logger logger = LoggerFactory.getLogger(IdentificationController.class);

	@Autowired
	IdentificationService identificationService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Identification> getAll() {

		List<Identification> identifications = identificationService.findAll();
		
		return identifications;	
	}

	@GetMapping(value = "/{identificationId}")
	@ResponseBody
	public IdentificationDTO getIdentification(@PathVariable Integer identificationId) {
		
		return (identificationService.getIdentificationDTOById(identificationId));
	}

 	@RequestMapping(value = "/addIdentification", method = RequestMethod.POST)
	public ResponseEntity<?> addIdentification(@RequestBody IdentificationDTO identificationDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = identificationService.addIdentification(identificationDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/identifications")
	public ResponseEntity<IdentificationPageDTO> getIdentifications(IdentificationSearchDTO identificationSearchDTO) {
 
		return identificationService.getIdentifications(identificationSearchDTO);
	}	

	@RequestMapping(value = "/updateIdentification", method = RequestMethod.POST)
	public ResponseEntity<?> updateIdentification(@RequestBody IdentificationDTO identificationDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = identificationService.updateIdentification(identificationDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
