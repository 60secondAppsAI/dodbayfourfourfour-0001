package com.dodbayfourfourfour.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class DeliveryOptionsPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<DeliveryOptionsDTO> deliveryOptionss;
}





