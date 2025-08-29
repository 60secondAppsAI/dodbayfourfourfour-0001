package com.dodbayfourfourfour.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.dodbayfourfourfour.domain.Security;
import com.dodbayfourfourfour.dto.SecurityDTO;
import com.dodbayfourfourfour.dto.SecuritySearchDTO;
import com.dodbayfourfourfour.dto.SecurityPageDTO;
import com.dodbayfourfourfour.dto.SecurityConvertCriteriaDTO;
import com.dodbayfourfourfour.service.GenericService;
import com.dodbayfourfourfour.dto.common.RequestDTO;
import com.dodbayfourfourfour.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface SecurityService extends GenericService<Security, Integer> {

	List<Security> findAll();

	ResultDTO addSecurity(SecurityDTO securityDTO, RequestDTO requestDTO);

	ResultDTO updateSecurity(SecurityDTO securityDTO, RequestDTO requestDTO);

    Page<Security> getAllSecuritys(Pageable pageable);

    Page<Security> getAllSecuritys(Specification<Security> spec, Pageable pageable);

	ResponseEntity<SecurityPageDTO> getSecuritys(SecuritySearchDTO securitySearchDTO);
	
	List<SecurityDTO> convertSecuritysToSecurityDTOs(List<Security> securitys, SecurityConvertCriteriaDTO convertCriteria);

	SecurityDTO getSecurityDTOById(Integer securityId);







}





