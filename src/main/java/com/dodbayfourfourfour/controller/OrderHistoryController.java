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

import com.dodbayfourfourfour.domain.OrderHistory;
import com.dodbayfourfourfour.dto.OrderHistoryDTO;
import com.dodbayfourfourfour.dto.OrderHistorySearchDTO;
import com.dodbayfourfourfour.dto.OrderHistoryPageDTO;
import com.dodbayfourfourfour.service.OrderHistoryService;
import com.dodbayfourfourfour.dto.common.RequestDTO;
import com.dodbayfourfourfour.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/orderHistory")
@RestController
public class OrderHistoryController {

	private final static Logger logger = LoggerFactory.getLogger(OrderHistoryController.class);

	@Autowired
	OrderHistoryService orderHistoryService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<OrderHistory> getAll() {

		List<OrderHistory> orderHistorys = orderHistoryService.findAll();
		
		return orderHistorys;	
	}

	@GetMapping(value = "/{orderHistoryId}")
	@ResponseBody
	public OrderHistoryDTO getOrderHistory(@PathVariable Integer orderHistoryId) {
		
		return (orderHistoryService.getOrderHistoryDTOById(orderHistoryId));
	}

 	@RequestMapping(value = "/addOrderHistory", method = RequestMethod.POST)
	public ResponseEntity<?> addOrderHistory(@RequestBody OrderHistoryDTO orderHistoryDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = orderHistoryService.addOrderHistory(orderHistoryDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/orderHistorys")
	public ResponseEntity<OrderHistoryPageDTO> getOrderHistorys(OrderHistorySearchDTO orderHistorySearchDTO) {
 
		return orderHistoryService.getOrderHistorys(orderHistorySearchDTO);
	}	

	@RequestMapping(value = "/updateOrderHistory", method = RequestMethod.POST)
	public ResponseEntity<?> updateOrderHistory(@RequestBody OrderHistoryDTO orderHistoryDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = orderHistoryService.updateOrderHistory(orderHistoryDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
