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

import com.dodbayfourfourfour.domain.ContactDetails;
import com.dodbayfourfourfour.dto.ContactDetailsDTO;
import com.dodbayfourfourfour.dto.ContactDetailsSearchDTO;
import com.dodbayfourfourfour.dto.ContactDetailsPageDTO;
import com.dodbayfourfourfour.service.ContactDetailsService;
import com.dodbayfourfourfour.dto.common.RequestDTO;
import com.dodbayfourfourfour.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/contactDetails")
@RestController
public class ContactDetailsController {

	private final static Logger logger = LoggerFactory.getLogger(ContactDetailsController.class);

	@Autowired
	ContactDetailsService contactDetailsService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ContactDetails> getAll() {

		List<ContactDetails> contactDetailss = contactDetailsService.findAll();
		
		return contactDetailss;	
	}

	@GetMapping(value = "/{contactDetailsId}")
	@ResponseBody
	public ContactDetailsDTO getContactDetails(@PathVariable Integer contactDetailsId) {
		
		return (contactDetailsService.getContactDetailsDTOById(contactDetailsId));
	}

 	@RequestMapping(value = "/addContactDetails", method = RequestMethod.POST)
	public ResponseEntity<?> addContactDetails(@RequestBody ContactDetailsDTO contactDetailsDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = contactDetailsService.addContactDetails(contactDetailsDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/contactDetailss")
	public ResponseEntity<ContactDetailsPageDTO> getContactDetailss(ContactDetailsSearchDTO contactDetailsSearchDTO) {
 
		return contactDetailsService.getContactDetailss(contactDetailsSearchDTO);
	}	

	@RequestMapping(value = "/updateContactDetails", method = RequestMethod.POST)
	public ResponseEntity<?> updateContactDetails(@RequestBody ContactDetailsDTO contactDetailsDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = contactDetailsService.updateContactDetails(contactDetailsDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
