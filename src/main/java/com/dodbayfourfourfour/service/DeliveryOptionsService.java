package com.dodbayfourfourfour.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.dodbayfourfourfour.domain.DeliveryOptions;
import com.dodbayfourfourfour.dto.DeliveryOptionsDTO;
import com.dodbayfourfourfour.dto.DeliveryOptionsSearchDTO;
import com.dodbayfourfourfour.dto.DeliveryOptionsPageDTO;
import com.dodbayfourfourfour.dto.DeliveryOptionsConvertCriteriaDTO;
import com.dodbayfourfourfour.service.GenericService;
import com.dodbayfourfourfour.dto.common.RequestDTO;
import com.dodbayfourfourfour.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface DeliveryOptionsService extends GenericService<DeliveryOptions, Integer> {

	List<DeliveryOptions> findAll();

	ResultDTO addDeliveryOptions(DeliveryOptionsDTO deliveryOptionsDTO, RequestDTO requestDTO);

	ResultDTO updateDeliveryOptions(DeliveryOptionsDTO deliveryOptionsDTO, RequestDTO requestDTO);

    Page<DeliveryOptions> getAllDeliveryOptionss(Pageable pageable);

    Page<DeliveryOptions> getAllDeliveryOptionss(Specification<DeliveryOptions> spec, Pageable pageable);

	ResponseEntity<DeliveryOptionsPageDTO> getDeliveryOptionss(DeliveryOptionsSearchDTO deliveryOptionsSearchDTO);
	
	List<DeliveryOptionsDTO> convertDeliveryOptionssToDeliveryOptionsDTOs(List<DeliveryOptions> deliveryOptionss, DeliveryOptionsConvertCriteriaDTO convertCriteria);

	DeliveryOptionsDTO getDeliveryOptionsDTOById(Integer deliveryOptionsId);







}





