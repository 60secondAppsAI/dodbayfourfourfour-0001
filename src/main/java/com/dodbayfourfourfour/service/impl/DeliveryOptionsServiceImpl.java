package com.dodbayfourfourfour.service.impl;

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



import com.dodbayfourfourfour.dao.GenericDAO;
import com.dodbayfourfourfour.service.GenericService;
import com.dodbayfourfourfour.service.impl.GenericServiceImpl;
import com.dodbayfourfourfour.dao.DeliveryOptionsDAO;
import com.dodbayfourfourfour.domain.DeliveryOptions;
import com.dodbayfourfourfour.dto.DeliveryOptionsDTO;
import com.dodbayfourfourfour.dto.DeliveryOptionsSearchDTO;
import com.dodbayfourfourfour.dto.DeliveryOptionsPageDTO;
import com.dodbayfourfourfour.dto.DeliveryOptionsConvertCriteriaDTO;
import com.dodbayfourfourfour.dto.common.RequestDTO;
import com.dodbayfourfourfour.dto.common.ResultDTO;
import com.dodbayfourfourfour.service.DeliveryOptionsService;
import com.dodbayfourfourfour.util.ControllerUtils;





@Service
public class DeliveryOptionsServiceImpl extends GenericServiceImpl<DeliveryOptions, Integer> implements DeliveryOptionsService {

    private final static Logger logger = LoggerFactory.getLogger(DeliveryOptionsServiceImpl.class);

	@Autowired
	DeliveryOptionsDAO deliveryOptionsDao;

	


	@Override
	public GenericDAO<DeliveryOptions, Integer> getDAO() {
		return (GenericDAO<DeliveryOptions, Integer>) deliveryOptionsDao;
	}
	
	public List<DeliveryOptions> findAll () {
		List<DeliveryOptions> deliveryOptionss = deliveryOptionsDao.findAll();
		
		return deliveryOptionss;	
		
	}

	public ResultDTO addDeliveryOptions(DeliveryOptionsDTO deliveryOptionsDTO, RequestDTO requestDTO) {

		DeliveryOptions deliveryOptions = new DeliveryOptions();

		deliveryOptions.setDeliveryOptionsId(deliveryOptionsDTO.getDeliveryOptionsId());


		deliveryOptions.setMethod(deliveryOptionsDTO.getMethod());


		deliveryOptions.setCost(deliveryOptionsDTO.getCost());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		deliveryOptions = deliveryOptionsDao.save(deliveryOptions);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<DeliveryOptions> getAllDeliveryOptionss(Pageable pageable) {
		return deliveryOptionsDao.findAll(pageable);
	}

	public Page<DeliveryOptions> getAllDeliveryOptionss(Specification<DeliveryOptions> spec, Pageable pageable) {
		return deliveryOptionsDao.findAll(spec, pageable);
	}

	public ResponseEntity<DeliveryOptionsPageDTO> getDeliveryOptionss(DeliveryOptionsSearchDTO deliveryOptionsSearchDTO) {
	
			Integer deliveryOptionsId = deliveryOptionsSearchDTO.getDeliveryOptionsId(); 
 			String method = deliveryOptionsSearchDTO.getMethod(); 
  			String sortBy = deliveryOptionsSearchDTO.getSortBy();
			String sortOrder = deliveryOptionsSearchDTO.getSortOrder();
			String searchQuery = deliveryOptionsSearchDTO.getSearchQuery();
			Integer page = deliveryOptionsSearchDTO.getPage();
			Integer size = deliveryOptionsSearchDTO.getSize();

	        Specification<DeliveryOptions> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, deliveryOptionsId, "deliveryOptionsId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, method, "method"); 
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("method")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<DeliveryOptions> deliveryOptionss = this.getAllDeliveryOptionss(spec, pageable);
		
		//System.out.println(String.valueOf(deliveryOptionss.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(deliveryOptionss.getTotalPages()));
		
		List<DeliveryOptions> deliveryOptionssList = deliveryOptionss.getContent();
		
		DeliveryOptionsConvertCriteriaDTO convertCriteria = new DeliveryOptionsConvertCriteriaDTO();
		List<DeliveryOptionsDTO> deliveryOptionsDTOs = this.convertDeliveryOptionssToDeliveryOptionsDTOs(deliveryOptionssList,convertCriteria);
		
		DeliveryOptionsPageDTO deliveryOptionsPageDTO = new DeliveryOptionsPageDTO();
		deliveryOptionsPageDTO.setDeliveryOptionss(deliveryOptionsDTOs);
		deliveryOptionsPageDTO.setTotalElements(deliveryOptionss.getTotalElements());
		return ResponseEntity.ok(deliveryOptionsPageDTO);
	}

	public List<DeliveryOptionsDTO> convertDeliveryOptionssToDeliveryOptionsDTOs(List<DeliveryOptions> deliveryOptionss, DeliveryOptionsConvertCriteriaDTO convertCriteria) {
		
		List<DeliveryOptionsDTO> deliveryOptionsDTOs = new ArrayList<DeliveryOptionsDTO>();
		
		for (DeliveryOptions deliveryOptions : deliveryOptionss) {
			deliveryOptionsDTOs.add(convertDeliveryOptionsToDeliveryOptionsDTO(deliveryOptions,convertCriteria));
		}
		
		return deliveryOptionsDTOs;

	}
	
	public DeliveryOptionsDTO convertDeliveryOptionsToDeliveryOptionsDTO(DeliveryOptions deliveryOptions, DeliveryOptionsConvertCriteriaDTO convertCriteria) {
		
		DeliveryOptionsDTO deliveryOptionsDTO = new DeliveryOptionsDTO();
		
		deliveryOptionsDTO.setDeliveryOptionsId(deliveryOptions.getDeliveryOptionsId());

	
		deliveryOptionsDTO.setMethod(deliveryOptions.getMethod());

	
		deliveryOptionsDTO.setCost(deliveryOptions.getCost());

	

		
		return deliveryOptionsDTO;
	}

	public ResultDTO updateDeliveryOptions(DeliveryOptionsDTO deliveryOptionsDTO, RequestDTO requestDTO) {
		
		DeliveryOptions deliveryOptions = deliveryOptionsDao.getById(deliveryOptionsDTO.getDeliveryOptionsId());

		deliveryOptions.setDeliveryOptionsId(ControllerUtils.setValue(deliveryOptions.getDeliveryOptionsId(), deliveryOptionsDTO.getDeliveryOptionsId()));

		deliveryOptions.setMethod(ControllerUtils.setValue(deliveryOptions.getMethod(), deliveryOptionsDTO.getMethod()));

		deliveryOptions.setCost(ControllerUtils.setValue(deliveryOptions.getCost(), deliveryOptionsDTO.getCost()));



        deliveryOptions = deliveryOptionsDao.save(deliveryOptions);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public DeliveryOptionsDTO getDeliveryOptionsDTOById(Integer deliveryOptionsId) {
	
		DeliveryOptions deliveryOptions = deliveryOptionsDao.getById(deliveryOptionsId);
			
		
		DeliveryOptionsConvertCriteriaDTO convertCriteria = new DeliveryOptionsConvertCriteriaDTO();
		return(this.convertDeliveryOptionsToDeliveryOptionsDTO(deliveryOptions,convertCriteria));
	}







}
