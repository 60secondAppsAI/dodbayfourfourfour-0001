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
import com.dodbayfourfourfour.dao.SellerProfileDAO;
import com.dodbayfourfourfour.domain.SellerProfile;
import com.dodbayfourfourfour.dto.SellerProfileDTO;
import com.dodbayfourfourfour.dto.SellerProfileSearchDTO;
import com.dodbayfourfourfour.dto.SellerProfilePageDTO;
import com.dodbayfourfourfour.dto.SellerProfileConvertCriteriaDTO;
import com.dodbayfourfourfour.dto.common.RequestDTO;
import com.dodbayfourfourfour.dto.common.ResultDTO;
import com.dodbayfourfourfour.service.SellerProfileService;
import com.dodbayfourfourfour.util.ControllerUtils;





@Service
public class SellerProfileServiceImpl extends GenericServiceImpl<SellerProfile, Integer> implements SellerProfileService {

    private final static Logger logger = LoggerFactory.getLogger(SellerProfileServiceImpl.class);

	@Autowired
	SellerProfileDAO sellerProfileDao;

	


	@Override
	public GenericDAO<SellerProfile, Integer> getDAO() {
		return (GenericDAO<SellerProfile, Integer>) sellerProfileDao;
	}
	
	public List<SellerProfile> findAll () {
		List<SellerProfile> sellerProfiles = sellerProfileDao.findAll();
		
		return sellerProfiles;	
		
	}

	public ResultDTO addSellerProfile(SellerProfileDTO sellerProfileDTO, RequestDTO requestDTO) {

		SellerProfile sellerProfile = new SellerProfile();

		sellerProfile.setSellerProfileId(sellerProfileDTO.getSellerProfileId());


		sellerProfile.setRating(sellerProfileDTO.getRating());


		sellerProfile.setBio(sellerProfileDTO.getBio());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		sellerProfile = sellerProfileDao.save(sellerProfile);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<SellerProfile> getAllSellerProfiles(Pageable pageable) {
		return sellerProfileDao.findAll(pageable);
	}

	public Page<SellerProfile> getAllSellerProfiles(Specification<SellerProfile> spec, Pageable pageable) {
		return sellerProfileDao.findAll(spec, pageable);
	}

	public ResponseEntity<SellerProfilePageDTO> getSellerProfiles(SellerProfileSearchDTO sellerProfileSearchDTO) {
	
			Integer sellerProfileId = sellerProfileSearchDTO.getSellerProfileId(); 
  			String bio = sellerProfileSearchDTO.getBio(); 
 			String sortBy = sellerProfileSearchDTO.getSortBy();
			String sortOrder = sellerProfileSearchDTO.getSortOrder();
			String searchQuery = sellerProfileSearchDTO.getSearchQuery();
			Integer page = sellerProfileSearchDTO.getPage();
			Integer size = sellerProfileSearchDTO.getSize();

	        Specification<SellerProfile> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, sellerProfileId, "sellerProfileId"); 
			
			
			spec = ControllerUtils.andIfNecessary(spec, bio, "bio"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("bio")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<SellerProfile> sellerProfiles = this.getAllSellerProfiles(spec, pageable);
		
		//System.out.println(String.valueOf(sellerProfiles.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(sellerProfiles.getTotalPages()));
		
		List<SellerProfile> sellerProfilesList = sellerProfiles.getContent();
		
		SellerProfileConvertCriteriaDTO convertCriteria = new SellerProfileConvertCriteriaDTO();
		List<SellerProfileDTO> sellerProfileDTOs = this.convertSellerProfilesToSellerProfileDTOs(sellerProfilesList,convertCriteria);
		
		SellerProfilePageDTO sellerProfilePageDTO = new SellerProfilePageDTO();
		sellerProfilePageDTO.setSellerProfiles(sellerProfileDTOs);
		sellerProfilePageDTO.setTotalElements(sellerProfiles.getTotalElements());
		return ResponseEntity.ok(sellerProfilePageDTO);
	}

	public List<SellerProfileDTO> convertSellerProfilesToSellerProfileDTOs(List<SellerProfile> sellerProfiles, SellerProfileConvertCriteriaDTO convertCriteria) {
		
		List<SellerProfileDTO> sellerProfileDTOs = new ArrayList<SellerProfileDTO>();
		
		for (SellerProfile sellerProfile : sellerProfiles) {
			sellerProfileDTOs.add(convertSellerProfileToSellerProfileDTO(sellerProfile,convertCriteria));
		}
		
		return sellerProfileDTOs;

	}
	
	public SellerProfileDTO convertSellerProfileToSellerProfileDTO(SellerProfile sellerProfile, SellerProfileConvertCriteriaDTO convertCriteria) {
		
		SellerProfileDTO sellerProfileDTO = new SellerProfileDTO();
		
		sellerProfileDTO.setSellerProfileId(sellerProfile.getSellerProfileId());

	
		sellerProfileDTO.setRating(sellerProfile.getRating());

	
		sellerProfileDTO.setBio(sellerProfile.getBio());

	

		
		return sellerProfileDTO;
	}

	public ResultDTO updateSellerProfile(SellerProfileDTO sellerProfileDTO, RequestDTO requestDTO) {
		
		SellerProfile sellerProfile = sellerProfileDao.getById(sellerProfileDTO.getSellerProfileId());

		sellerProfile.setSellerProfileId(ControllerUtils.setValue(sellerProfile.getSellerProfileId(), sellerProfileDTO.getSellerProfileId()));

		sellerProfile.setRating(ControllerUtils.setValue(sellerProfile.getRating(), sellerProfileDTO.getRating()));

		sellerProfile.setBio(ControllerUtils.setValue(sellerProfile.getBio(), sellerProfileDTO.getBio()));



        sellerProfile = sellerProfileDao.save(sellerProfile);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public SellerProfileDTO getSellerProfileDTOById(Integer sellerProfileId) {
	
		SellerProfile sellerProfile = sellerProfileDao.getById(sellerProfileId);
			
		
		SellerProfileConvertCriteriaDTO convertCriteria = new SellerProfileConvertCriteriaDTO();
		return(this.convertSellerProfileToSellerProfileDTO(sellerProfile,convertCriteria));
	}







}
