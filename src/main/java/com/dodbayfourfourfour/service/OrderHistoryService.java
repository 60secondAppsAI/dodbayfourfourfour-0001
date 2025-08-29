package com.dodbayfourfourfour.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.dodbayfourfourfour.domain.OrderHistory;
import com.dodbayfourfourfour.dto.OrderHistoryDTO;
import com.dodbayfourfourfour.dto.OrderHistorySearchDTO;
import com.dodbayfourfourfour.dto.OrderHistoryPageDTO;
import com.dodbayfourfourfour.dto.OrderHistoryConvertCriteriaDTO;
import com.dodbayfourfourfour.service.GenericService;
import com.dodbayfourfourfour.dto.common.RequestDTO;
import com.dodbayfourfourfour.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface OrderHistoryService extends GenericService<OrderHistory, Integer> {

	List<OrderHistory> findAll();

	ResultDTO addOrderHistory(OrderHistoryDTO orderHistoryDTO, RequestDTO requestDTO);

	ResultDTO updateOrderHistory(OrderHistoryDTO orderHistoryDTO, RequestDTO requestDTO);

    Page<OrderHistory> getAllOrderHistorys(Pageable pageable);

    Page<OrderHistory> getAllOrderHistorys(Specification<OrderHistory> spec, Pageable pageable);

	ResponseEntity<OrderHistoryPageDTO> getOrderHistorys(OrderHistorySearchDTO orderHistorySearchDTO);
	
	List<OrderHistoryDTO> convertOrderHistorysToOrderHistoryDTOs(List<OrderHistory> orderHistorys, OrderHistoryConvertCriteriaDTO convertCriteria);

	OrderHistoryDTO getOrderHistoryDTOById(Integer orderHistoryId);







}





