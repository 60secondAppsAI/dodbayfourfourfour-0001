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

import com.dodbayfourfourfour.domain.SellerProfile;
import com.dodbayfourfourfour.dto.SellerProfileDTO;
import com.dodbayfourfourfour.dto.SellerProfileSearchDTO;
import com.dodbayfourfourfour.dto.SellerProfilePageDTO;
import com.dodbayfourfourfour.service.SellerProfileService;
import com.dodbayfourfourfour.dto.common.RequestDTO;
import com.dodbayfourfourfour.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/sellerProfile")
@RestController
public class SellerProfileController {

	private final static Logger logger = LoggerFactory.getLogger(SellerProfileController.class);

	@Autowired
	SellerProfileService sellerProfileService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<SellerProfile> getAll() {

		List<SellerProfile> sellerProfiles = sellerProfileService.findAll();
		
		return sellerProfiles;	
	}

	@GetMapping(value = "/{sellerProfileId}")
	@ResponseBody
	public SellerProfileDTO getSellerProfile(@PathVariable Integer sellerProfileId) {
		
		return (sellerProfileService.getSellerProfileDTOById(sellerProfileId));
	}

 	@RequestMapping(value = "/addSellerProfile", method = RequestMethod.POST)
	public ResponseEntity<?> addSellerProfile(@RequestBody SellerProfileDTO sellerProfileDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = sellerProfileService.addSellerProfile(sellerProfileDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/sellerProfiles")
	public ResponseEntity<SellerProfilePageDTO> getSellerProfiles(SellerProfileSearchDTO sellerProfileSearchDTO) {
 
		return sellerProfileService.getSellerProfiles(sellerProfileSearchDTO);
	}	

	@RequestMapping(value = "/updateSellerProfile", method = RequestMethod.POST)
	public ResponseEntity<?> updateSellerProfile(@RequestBody SellerProfileDTO sellerProfileDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = sellerProfileService.updateSellerProfile(sellerProfileDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
