package com.ds.app.dto;

import java.util.List;

import org.springframework.stereotype.Component;

import com.ds.app.entity.Audiance;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class BookingInfoClientResponseDTO {

	private int bookingId;
	private String matchDate;
	private String cityName;
	
	private List<Audiance> allAudiance;
}
