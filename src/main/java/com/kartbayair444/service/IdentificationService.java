package com.kartbayair444.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair444.domain.Identification;
import com.kartbayair444.dto.IdentificationDTO;
import com.kartbayair444.dto.IdentificationSearchDTO;
import com.kartbayair444.dto.IdentificationPageDTO;
import com.kartbayair444.dto.IdentificationConvertCriteriaDTO;
import com.kartbayair444.service.GenericService;
import com.kartbayair444.dto.common.RequestDTO;
import com.kartbayair444.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface IdentificationService extends GenericService<Identification, Integer> {

	List<Identification> findAll();

	ResultDTO addIdentification(IdentificationDTO identificationDTO, RequestDTO requestDTO);

	ResultDTO updateIdentification(IdentificationDTO identificationDTO, RequestDTO requestDTO);

    Page<Identification> getAllIdentifications(Pageable pageable);

    Page<Identification> getAllIdentifications(Specification<Identification> spec, Pageable pageable);

	ResponseEntity<IdentificationPageDTO> getIdentifications(IdentificationSearchDTO identificationSearchDTO);
	
	List<IdentificationDTO> convertIdentificationsToIdentificationDTOs(List<Identification> identifications, IdentificationConvertCriteriaDTO convertCriteria);

	IdentificationDTO getIdentificationDTOById(Integer identificationId);







}





