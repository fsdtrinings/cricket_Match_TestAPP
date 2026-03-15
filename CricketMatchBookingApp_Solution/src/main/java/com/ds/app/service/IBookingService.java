package com.ds.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ds.app.dto.BookingInfoAdminResponseDTO;
import com.ds.app.dto.BookingInfoClientResponseDTO;
import com.ds.app.entity.Audiance;
import com.ds.app.entity.Booking;

@Service
public interface IBookingService {

	public String doBooking(List<Audiance> allAudiance);
	public int countAudianceByMatchdate(String matchDate);
	public List<BookingInfoAdminResponseDTO> getAudianceDetailsByMatch(String matchDate);
	
	public List<Booking> getBookingDetailsByClient(int bookingId);
}
