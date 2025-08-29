package com.dodbayfourfourfour.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.dodbayfourfourfour.util.Util;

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

import com.dodbayfourfourfour.domain.DeliveryOptions;
import com.dodbayfourfourfour.dto.DeliveryOptionsDTO;
import com.dodbayfourfourfour.dto.DeliveryOptionsSearchDTO;
import com.dodbayfourfourfour.dto.DeliveryOptionsPageDTO;
import com.dodbayfourfourfour.service.DeliveryOptionsService;
import com.dodbayfourfourfour.dto.common.RequestDTO;
import com.dodbayfourfourfour.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/deliveryOptions")
@RestController
public class DeliveryOptionsController {

	private final static Logger logger = LoggerFactory.getLogger(DeliveryOptionsController.class);

	@Autowired
	DeliveryOptionsService deliveryOptionsService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<DeliveryOptions> getAll() {

		List<DeliveryOptions> deliveryOptionss = deliveryOptionsService.findAll();
		
		return deliveryOptionss;	
	}

	@GetMapping(value = "/{deliveryOptionsId}")
	@ResponseBody
	public DeliveryOptionsDTO getDeliveryOptions(@PathVariable Integer deliveryOptionsId) {
		
		return (deliveryOptionsService.getDeliveryOptionsDTOById(deliveryOptionsId));
	}

 	@RequestMapping(value = "/addDeliveryOptions", method = RequestMethod.POST)
	public ResponseEntity<?> addDeliveryOptions(@RequestBody DeliveryOptionsDTO deliveryOptionsDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = deliveryOptionsService.addDeliveryOptions(deliveryOptionsDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/deliveryOptionss")
	public ResponseEntity<DeliveryOptionsPageDTO> getDeliveryOptionss(DeliveryOptionsSearchDTO deliveryOptionsSearchDTO) {
 
		return deliveryOptionsService.getDeliveryOptionss(deliveryOptionsSearchDTO);
	}	

	@RequestMapping(value = "/updateDeliveryOptions", method = RequestMethod.POST)
	public ResponseEntity<?> updateDeliveryOptions(@RequestBody DeliveryOptionsDTO deliveryOptionsDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = deliveryOptionsService.updateDeliveryOptions(deliveryOptionsDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
