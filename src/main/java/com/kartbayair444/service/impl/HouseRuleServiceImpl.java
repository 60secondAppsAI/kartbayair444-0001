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
import com.kartbayair444.dao.HouseRuleDAO;
import com.kartbayair444.domain.HouseRule;
import com.kartbayair444.dto.HouseRuleDTO;
import com.kartbayair444.dto.HouseRuleSearchDTO;
import com.kartbayair444.dto.HouseRulePageDTO;
import com.kartbayair444.dto.HouseRuleConvertCriteriaDTO;
import com.kartbayair444.dto.common.RequestDTO;
import com.kartbayair444.dto.common.ResultDTO;
import com.kartbayair444.service.HouseRuleService;
import com.kartbayair444.util.ControllerUtils;





@Service
public class HouseRuleServiceImpl extends GenericServiceImpl<HouseRule, Integer> implements HouseRuleService {

    private final static Logger logger = LoggerFactory.getLogger(HouseRuleServiceImpl.class);

	@Autowired
	HouseRuleDAO houseRuleDao;

	


	@Override
	public GenericDAO<HouseRule, Integer> getDAO() {
		return (GenericDAO<HouseRule, Integer>) houseRuleDao;
	}
	
	public List<HouseRule> findAll () {
		List<HouseRule> houseRules = houseRuleDao.findAll();
		
		return houseRules;	
		
	}

	public ResultDTO addHouseRule(HouseRuleDTO houseRuleDTO, RequestDTO requestDTO) {

		HouseRule houseRule = new HouseRule();

		houseRule.setHouseRuleId(houseRuleDTO.getHouseRuleId());


		houseRule.setDescription(houseRuleDTO.getDescription());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		houseRule = houseRuleDao.save(houseRule);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<HouseRule> getAllHouseRules(Pageable pageable) {
		return houseRuleDao.findAll(pageable);
	}

	public Page<HouseRule> getAllHouseRules(Specification<HouseRule> spec, Pageable pageable) {
		return houseRuleDao.findAll(spec, pageable);
	}

	public ResponseEntity<HouseRulePageDTO> getHouseRules(HouseRuleSearchDTO houseRuleSearchDTO) {
	
			Integer houseRuleId = houseRuleSearchDTO.getHouseRuleId(); 
 			String description = houseRuleSearchDTO.getDescription(); 
 			String sortBy = houseRuleSearchDTO.getSortBy();
			String sortOrder = houseRuleSearchDTO.getSortOrder();
			String searchQuery = houseRuleSearchDTO.getSearchQuery();
			Integer page = houseRuleSearchDTO.getPage();
			Integer size = houseRuleSearchDTO.getSize();

	        Specification<HouseRule> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, houseRuleId, "houseRuleId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<HouseRule> houseRules = this.getAllHouseRules(spec, pageable);
		
		//System.out.println(String.valueOf(houseRules.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(houseRules.getTotalPages()));
		
		List<HouseRule> houseRulesList = houseRules.getContent();
		
		HouseRuleConvertCriteriaDTO convertCriteria = new HouseRuleConvertCriteriaDTO();
		List<HouseRuleDTO> houseRuleDTOs = this.convertHouseRulesToHouseRuleDTOs(houseRulesList,convertCriteria);
		
		HouseRulePageDTO houseRulePageDTO = new HouseRulePageDTO();
		houseRulePageDTO.setHouseRules(houseRuleDTOs);
		houseRulePageDTO.setTotalElements(houseRules.getTotalElements());
		return ResponseEntity.ok(houseRulePageDTO);
	}

	public List<HouseRuleDTO> convertHouseRulesToHouseRuleDTOs(List<HouseRule> houseRules, HouseRuleConvertCriteriaDTO convertCriteria) {
		
		List<HouseRuleDTO> houseRuleDTOs = new ArrayList<HouseRuleDTO>();
		
		for (HouseRule houseRule : houseRules) {
			houseRuleDTOs.add(convertHouseRuleToHouseRuleDTO(houseRule,convertCriteria));
		}
		
		return houseRuleDTOs;

	}
	
	public HouseRuleDTO convertHouseRuleToHouseRuleDTO(HouseRule houseRule, HouseRuleConvertCriteriaDTO convertCriteria) {
		
		HouseRuleDTO houseRuleDTO = new HouseRuleDTO();
		
		houseRuleDTO.setHouseRuleId(houseRule.getHouseRuleId());

	
		houseRuleDTO.setDescription(houseRule.getDescription());

	

		
		return houseRuleDTO;
	}

	public ResultDTO updateHouseRule(HouseRuleDTO houseRuleDTO, RequestDTO requestDTO) {
		
		HouseRule houseRule = houseRuleDao.getById(houseRuleDTO.getHouseRuleId());

		houseRule.setHouseRuleId(ControllerUtils.setValue(houseRule.getHouseRuleId(), houseRuleDTO.getHouseRuleId()));

		houseRule.setDescription(ControllerUtils.setValue(houseRule.getDescription(), houseRuleDTO.getDescription()));



        houseRule = houseRuleDao.save(houseRule);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public HouseRuleDTO getHouseRuleDTOById(Integer houseRuleId) {
	
		HouseRule houseRule = houseRuleDao.getById(houseRuleId);
			
		
		HouseRuleConvertCriteriaDTO convertCriteria = new HouseRuleConvertCriteriaDTO();
		return(this.convertHouseRuleToHouseRuleDTO(houseRule,convertCriteria));
	}







}
