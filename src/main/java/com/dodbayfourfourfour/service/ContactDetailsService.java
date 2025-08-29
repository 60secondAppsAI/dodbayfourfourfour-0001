package com.dodbayfourfourfour.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.dodbayfourfourfour.domain.ContactDetails;
import com.dodbayfourfourfour.dto.ContactDetailsDTO;
import com.dodbayfourfourfour.dto.ContactDetailsSearchDTO;
import com.dodbayfourfourfour.dto.ContactDetailsPageDTO;
import com.dodbayfourfourfour.dto.ContactDetailsConvertCriteriaDTO;
import com.dodbayfourfourfour.service.GenericService;
import com.dodbayfourfourfour.dto.common.RequestDTO;
import com.dodbayfourfourfour.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ContactDetailsService extends GenericService<ContactDetails, Integer> {

	List<ContactDetails> findAll();

	ResultDTO addContactDetails(ContactDetailsDTO contactDetailsDTO, RequestDTO requestDTO);

	ResultDTO updateContactDetails(ContactDetailsDTO contactDetailsDTO, RequestDTO requestDTO);

    Page<ContactDetails> getAllContactDetailss(Pageable pageable);

    Page<ContactDetails> getAllContactDetailss(Specification<ContactDetails> spec, Pageable pageable);

	ResponseEntity<ContactDetailsPageDTO> getContactDetailss(ContactDetailsSearchDTO contactDetailsSearchDTO);
	
	List<ContactDetailsDTO> convertContactDetailssToContactDetailsDTOs(List<ContactDetails> contactDetailss, ContactDetailsConvertCriteriaDTO convertCriteria);

	ContactDetailsDTO getContactDetailsDTOById(Integer contactDetailsId);







}





