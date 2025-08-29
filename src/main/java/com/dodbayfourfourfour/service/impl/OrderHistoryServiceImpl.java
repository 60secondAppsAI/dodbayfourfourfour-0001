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
import com.dodbayfourfourfour.dao.OrderHistoryDAO;
import com.dodbayfourfourfour.domain.OrderHistory;
import com.dodbayfourfourfour.dto.OrderHistoryDTO;
import com.dodbayfourfourfour.dto.OrderHistorySearchDTO;
import com.dodbayfourfourfour.dto.OrderHistoryPageDTO;
import com.dodbayfourfourfour.dto.OrderHistoryConvertCriteriaDTO;
import com.dodbayfourfourfour.dto.common.RequestDTO;
import com.dodbayfourfourfour.dto.common.ResultDTO;
import com.dodbayfourfourfour.service.OrderHistoryService;
import com.dodbayfourfourfour.util.ControllerUtils;





@Service
public class OrderHistoryServiceImpl extends GenericServiceImpl<OrderHistory, Integer> implements OrderHistoryService {

    private final static Logger logger = LoggerFactory.getLogger(OrderHistoryServiceImpl.class);

	@Autowired
	OrderHistoryDAO orderHistoryDao;

	


	@Override
	public GenericDAO<OrderHistory, Integer> getDAO() {
		return (GenericDAO<OrderHistory, Integer>) orderHistoryDao;
	}
	
	public List<OrderHistory> findAll () {
		List<OrderHistory> orderHistorys = orderHistoryDao.findAll();
		
		return orderHistorys;	
		
	}

	public ResultDTO addOrderHistory(OrderHistoryDTO orderHistoryDTO, RequestDTO requestDTO) {

		OrderHistory orderHistory = new OrderHistory();

		orderHistory.setOrderHistoryId(orderHistoryDTO.getOrderHistoryId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		orderHistory = orderHistoryDao.save(orderHistory);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<OrderHistory> getAllOrderHistorys(Pageable pageable) {
		return orderHistoryDao.findAll(pageable);
	}

	public Page<OrderHistory> getAllOrderHistorys(Specification<OrderHistory> spec, Pageable pageable) {
		return orderHistoryDao.findAll(spec, pageable);
	}

	public ResponseEntity<OrderHistoryPageDTO> getOrderHistorys(OrderHistorySearchDTO orderHistorySearchDTO) {
	
			Integer orderHistoryId = orderHistorySearchDTO.getOrderHistoryId(); 
 			String sortBy = orderHistorySearchDTO.getSortBy();
			String sortOrder = orderHistorySearchDTO.getSortOrder();
			String searchQuery = orderHistorySearchDTO.getSearchQuery();
			Integer page = orderHistorySearchDTO.getPage();
			Integer size = orderHistorySearchDTO.getSize();

	        Specification<OrderHistory> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, orderHistoryId, "orderHistoryId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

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

		Page<OrderHistory> orderHistorys = this.getAllOrderHistorys(spec, pageable);
		
		//System.out.println(String.valueOf(orderHistorys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(orderHistorys.getTotalPages()));
		
		List<OrderHistory> orderHistorysList = orderHistorys.getContent();
		
		OrderHistoryConvertCriteriaDTO convertCriteria = new OrderHistoryConvertCriteriaDTO();
		List<OrderHistoryDTO> orderHistoryDTOs = this.convertOrderHistorysToOrderHistoryDTOs(orderHistorysList,convertCriteria);
		
		OrderHistoryPageDTO orderHistoryPageDTO = new OrderHistoryPageDTO();
		orderHistoryPageDTO.setOrderHistorys(orderHistoryDTOs);
		orderHistoryPageDTO.setTotalElements(orderHistorys.getTotalElements());
		return ResponseEntity.ok(orderHistoryPageDTO);
	}

	public List<OrderHistoryDTO> convertOrderHistorysToOrderHistoryDTOs(List<OrderHistory> orderHistorys, OrderHistoryConvertCriteriaDTO convertCriteria) {
		
		List<OrderHistoryDTO> orderHistoryDTOs = new ArrayList<OrderHistoryDTO>();
		
		for (OrderHistory orderHistory : orderHistorys) {
			orderHistoryDTOs.add(convertOrderHistoryToOrderHistoryDTO(orderHistory,convertCriteria));
		}
		
		return orderHistoryDTOs;

	}
	
	public OrderHistoryDTO convertOrderHistoryToOrderHistoryDTO(OrderHistory orderHistory, OrderHistoryConvertCriteriaDTO convertCriteria) {
		
		OrderHistoryDTO orderHistoryDTO = new OrderHistoryDTO();
		
		orderHistoryDTO.setOrderHistoryId(orderHistory.getOrderHistoryId());

	

		
		return orderHistoryDTO;
	}

	public ResultDTO updateOrderHistory(OrderHistoryDTO orderHistoryDTO, RequestDTO requestDTO) {
		
		OrderHistory orderHistory = orderHistoryDao.getById(orderHistoryDTO.getOrderHistoryId());

		orderHistory.setOrderHistoryId(ControllerUtils.setValue(orderHistory.getOrderHistoryId(), orderHistoryDTO.getOrderHistoryId()));



        orderHistory = orderHistoryDao.save(orderHistory);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public OrderHistoryDTO getOrderHistoryDTOById(Integer orderHistoryId) {
	
		OrderHistory orderHistory = orderHistoryDao.getById(orderHistoryId);
			
		
		OrderHistoryConvertCriteriaDTO convertCriteria = new OrderHistoryConvertCriteriaDTO();
		return(this.convertOrderHistoryToOrderHistoryDTO(orderHistory,convertCriteria));
	}







}
