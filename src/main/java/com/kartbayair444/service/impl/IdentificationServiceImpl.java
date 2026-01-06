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
import com.kartbayair444.dao.IdentificationDAO;
import com.kartbayair444.domain.Identification;
import com.kartbayair444.dto.IdentificationDTO;
import com.kartbayair444.dto.IdentificationSearchDTO;
import com.kartbayair444.dto.IdentificationPageDTO;
import com.kartbayair444.dto.IdentificationConvertCriteriaDTO;
import com.kartbayair444.dto.common.RequestDTO;
import com.kartbayair444.dto.common.ResultDTO;
import com.kartbayair444.service.IdentificationService;
import com.kartbayair444.util.ControllerUtils;





@Service
public class IdentificationServiceImpl extends GenericServiceImpl<Identification, Integer> implements IdentificationService {

    private final static Logger logger = LoggerFactory.getLogger(IdentificationServiceImpl.class);

	@Autowired
	IdentificationDAO identificationDao;

	


	@Override
	public GenericDAO<Identification, Integer> getDAO() {
		return (GenericDAO<Identification, Integer>) identificationDao;
	}
	
	public List<Identification> findAll () {
		List<Identification> identifications = identificationDao.findAll();
		
		return identifications;	
		
	}

	public ResultDTO addIdentification(IdentificationDTO identificationDTO, RequestDTO requestDTO) {

		Identification identification = new Identification();

		identification.setIdentificationId(identificationDTO.getIdentificationId());


		identification.setType(identificationDTO.getType());


		identification.setExpirationDate(identificationDTO.getExpirationDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		identification = identificationDao.save(identification);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Identification> getAllIdentifications(Pageable pageable) {
		return identificationDao.findAll(pageable);
	}

	public Page<Identification> getAllIdentifications(Specification<Identification> spec, Pageable pageable) {
		return identificationDao.findAll(spec, pageable);
	}

	public ResponseEntity<IdentificationPageDTO> getIdentifications(IdentificationSearchDTO identificationSearchDTO) {
	
			Integer identificationId = identificationSearchDTO.getIdentificationId(); 
 			String type = identificationSearchDTO.getType(); 
   			String sortBy = identificationSearchDTO.getSortBy();
			String sortOrder = identificationSearchDTO.getSortOrder();
			String searchQuery = identificationSearchDTO.getSearchQuery();
			Integer page = identificationSearchDTO.getPage();
			Integer size = identificationSearchDTO.getSize();

	        Specification<Identification> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, identificationId, "identificationId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, type, "type"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("type")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Identification> identifications = this.getAllIdentifications(spec, pageable);
		
		//System.out.println(String.valueOf(identifications.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(identifications.getTotalPages()));
		
		List<Identification> identificationsList = identifications.getContent();
		
		IdentificationConvertCriteriaDTO convertCriteria = new IdentificationConvertCriteriaDTO();
		List<IdentificationDTO> identificationDTOs = this.convertIdentificationsToIdentificationDTOs(identificationsList,convertCriteria);
		
		IdentificationPageDTO identificationPageDTO = new IdentificationPageDTO();
		identificationPageDTO.setIdentifications(identificationDTOs);
		identificationPageDTO.setTotalElements(identifications.getTotalElements());
		return ResponseEntity.ok(identificationPageDTO);
	}

	public List<IdentificationDTO> convertIdentificationsToIdentificationDTOs(List<Identification> identifications, IdentificationConvertCriteriaDTO convertCriteria) {
		
		List<IdentificationDTO> identificationDTOs = new ArrayList<IdentificationDTO>();
		
		for (Identification identification : identifications) {
			identificationDTOs.add(convertIdentificationToIdentificationDTO(identification,convertCriteria));
		}
		
		return identificationDTOs;

	}
	
	public IdentificationDTO convertIdentificationToIdentificationDTO(Identification identification, IdentificationConvertCriteriaDTO convertCriteria) {
		
		IdentificationDTO identificationDTO = new IdentificationDTO();
		
		identificationDTO.setIdentificationId(identification.getIdentificationId());

	
		identificationDTO.setType(identification.getType());

	
		identificationDTO.setExpirationDate(identification.getExpirationDate());

	

		
		return identificationDTO;
	}

	public ResultDTO updateIdentification(IdentificationDTO identificationDTO, RequestDTO requestDTO) {
		
		Identification identification = identificationDao.getById(identificationDTO.getIdentificationId());

		identification.setIdentificationId(ControllerUtils.setValue(identification.getIdentificationId(), identificationDTO.getIdentificationId()));

		identification.setType(ControllerUtils.setValue(identification.getType(), identificationDTO.getType()));

		identification.setExpirationDate(ControllerUtils.setValue(identification.getExpirationDate(), identificationDTO.getExpirationDate()));



        identification = identificationDao.save(identification);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public IdentificationDTO getIdentificationDTOById(Integer identificationId) {
	
		Identification identification = identificationDao.getById(identificationId);
			
		
		IdentificationConvertCriteriaDTO convertCriteria = new IdentificationConvertCriteriaDTO();
		return(this.convertIdentificationToIdentificationDTO(identification,convertCriteria));
	}







}
