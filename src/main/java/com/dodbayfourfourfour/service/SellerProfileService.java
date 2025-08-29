package com.dodbayfourfourfour.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.dodbayfourfourfour.domain.SellerProfile;
import com.dodbayfourfourfour.dto.SellerProfileDTO;
import com.dodbayfourfourfour.dto.SellerProfileSearchDTO;
import com.dodbayfourfourfour.dto.SellerProfilePageDTO;
import com.dodbayfourfourfour.dto.SellerProfileConvertCriteriaDTO;
import com.dodbayfourfourfour.service.GenericService;
import com.dodbayfourfourfour.dto.common.RequestDTO;
import com.dodbayfourfourfour.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface SellerProfileService extends GenericService<SellerProfile, Integer> {

	List<SellerProfile> findAll();

	ResultDTO addSellerProfile(SellerProfileDTO sellerProfileDTO, RequestDTO requestDTO);

	ResultDTO updateSellerProfile(SellerProfileDTO sellerProfileDTO, RequestDTO requestDTO);

    Page<SellerProfile> getAllSellerProfiles(Pageable pageable);

    Page<SellerProfile> getAllSellerProfiles(Specification<SellerProfile> spec, Pageable pageable);

	ResponseEntity<SellerProfilePageDTO> getSellerProfiles(SellerProfileSearchDTO sellerProfileSearchDTO);
	
	List<SellerProfileDTO> convertSellerProfilesToSellerProfileDTOs(List<SellerProfile> sellerProfiles, SellerProfileConvertCriteriaDTO convertCriteria);

	SellerProfileDTO getSellerProfileDTOById(Integer sellerProfileId);







}





