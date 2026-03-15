package com.ds.app.dto;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingInfoAdminResponseDTO {

	int seatNumber;
	String audianceName;
	String gender;
}
