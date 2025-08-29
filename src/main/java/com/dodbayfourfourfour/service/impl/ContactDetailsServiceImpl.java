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
import com.dodbayfourfourfour.dao.ContactDetailsDAO;
import com.dodbayfourfourfour.domain.ContactDetails;
import com.dodbayfourfourfour.dto.ContactDetailsDTO;
import com.dodbayfourfourfour.dto.ContactDetailsSearchDTO;
import com.dodbayfourfourfour.dto.ContactDetailsPageDTO;
import com.dodbayfourfourfour.dto.ContactDetailsConvertCriteriaDTO;
import com.dodbayfourfourfour.dto.common.RequestDTO;
import com.dodbayfourfourfour.dto.common.ResultDTO;
import com.dodbayfourfourfour.service.ContactDetailsService;
import com.dodbayfourfourfour.util.ControllerUtils;





@Service
public class ContactDetailsServiceImpl extends GenericServiceImpl<ContactDetails, Integer> implements ContactDetailsService {

    private final static Logger logger = LoggerFactory.getLogger(ContactDetailsServiceImpl.class);

	@Autowired
	ContactDetailsDAO contactDetailsDao;

	


	@Override
	public GenericDAO<ContactDetails, Integer> getDAO() {
		return (GenericDAO<ContactDetails, Integer>) contactDetailsDao;
	}
	
	public List<ContactDetails> findAll () {
		List<ContactDetails> contactDetailss = contactDetailsDao.findAll();
		
		return contactDetailss;	
		
	}

	public ResultDTO addContactDetails(ContactDetailsDTO contactDetailsDTO, RequestDTO requestDTO) {

		ContactDetails contactDetails = new ContactDetails();

		contactDetails.setContactDetailsId(contactDetailsDTO.getContactDetailsId());


		contactDetails.setPhoneNumber(contactDetailsDTO.getPhoneNumber());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		contactDetails = contactDetailsDao.save(contactDetails);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ContactDetails> getAllContactDetailss(Pageable pageable) {
		return contactDetailsDao.findAll(pageable);
	}

	public Page<ContactDetails> getAllContactDetailss(Specification<ContactDetails> spec, Pageable pageable) {
		return contactDetailsDao.findAll(spec, pageable);
	}

	public ResponseEntity<ContactDetailsPageDTO> getContactDetailss(ContactDetailsSearchDTO contactDetailsSearchDTO) {
	
			Integer contactDetailsId = contactDetailsSearchDTO.getContactDetailsId(); 
 			String phoneNumber = contactDetailsSearchDTO.getPhoneNumber(); 
 			String sortBy = contactDetailsSearchDTO.getSortBy();
			String sortOrder = contactDetailsSearchDTO.getSortOrder();
			String searchQuery = contactDetailsSearchDTO.getSearchQuery();
			Integer page = contactDetailsSearchDTO.getPage();
			Integer size = contactDetailsSearchDTO.getSize();

	        Specification<ContactDetails> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, contactDetailsId, "contactDetailsId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, phoneNumber, "phoneNumber"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("phoneNumber")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<ContactDetails> contactDetailss = this.getAllContactDetailss(spec, pageable);
		
		//System.out.println(String.valueOf(contactDetailss.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(contactDetailss.getTotalPages()));
		
		List<ContactDetails> contactDetailssList = contactDetailss.getContent();
		
		ContactDetailsConvertCriteriaDTO convertCriteria = new ContactDetailsConvertCriteriaDTO();
		List<ContactDetailsDTO> contactDetailsDTOs = this.convertContactDetailssToContactDetailsDTOs(contactDetailssList,convertCriteria);
		
		ContactDetailsPageDTO contactDetailsPageDTO = new ContactDetailsPageDTO();
		contactDetailsPageDTO.setContactDetailss(contactDetailsDTOs);
		contactDetailsPageDTO.setTotalElements(contactDetailss.getTotalElements());
		return ResponseEntity.ok(contactDetailsPageDTO);
	}

	public List<ContactDetailsDTO> convertContactDetailssToContactDetailsDTOs(List<ContactDetails> contactDetailss, ContactDetailsConvertCriteriaDTO convertCriteria) {
		
		List<ContactDetailsDTO> contactDetailsDTOs = new ArrayList<ContactDetailsDTO>();
		
		for (ContactDetails contactDetails : contactDetailss) {
			contactDetailsDTOs.add(convertContactDetailsToContactDetailsDTO(contactDetails,convertCriteria));
		}
		
		return contactDetailsDTOs;

	}
	
	public ContactDetailsDTO convertContactDetailsToContactDetailsDTO(ContactDetails contactDetails, ContactDetailsConvertCriteriaDTO convertCriteria) {
		
		ContactDetailsDTO contactDetailsDTO = new ContactDetailsDTO();
		
		contactDetailsDTO.setContactDetailsId(contactDetails.getContactDetailsId());

	
		contactDetailsDTO.setPhoneNumber(contactDetails.getPhoneNumber());

	

		
		return contactDetailsDTO;
	}

	public ResultDTO updateContactDetails(ContactDetailsDTO contactDetailsDTO, RequestDTO requestDTO) {
		
		ContactDetails contactDetails = contactDetailsDao.getById(contactDetailsDTO.getContactDetailsId());

		contactDetails.setContactDetailsId(ControllerUtils.setValue(contactDetails.getContactDetailsId(), contactDetailsDTO.getContactDetailsId()));

		contactDetails.setPhoneNumber(ControllerUtils.setValue(contactDetails.getPhoneNumber(), contactDetailsDTO.getPhoneNumber()));



        contactDetails = contactDetailsDao.save(contactDetails);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ContactDetailsDTO getContactDetailsDTOById(Integer contactDetailsId) {
	
		ContactDetails contactDetails = contactDetailsDao.getById(contactDetailsId);
			
		
		ContactDetailsConvertCriteriaDTO convertCriteria = new ContactDetailsConvertCriteriaDTO();
		return(this.convertContactDetailsToContactDetailsDTO(contactDetails,convertCriteria));
	}







}
