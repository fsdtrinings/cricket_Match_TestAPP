package com.ds.app.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ds.app.dto.BookingInfoAdminResponseDTO;
import com.ds.app.entity.Audiance;
import com.ds.app.entity.Booking;
import com.ds.app.repository.IAudianceRepository;
import com.ds.app.service.IBookingService;

@Service
public class BookingServiceImpl implements IBookingService {

	@Autowired
	IAudianceRepository audianceRepo;
	
	
	@Override
	public String doBooking(List<Audiance> allAudiance) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int countAudianceByMatchdate(String matchDate) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public List<BookingInfoAdminResponseDTO> getAudianceDetailsByMatch(String matchDate) {
		List<Audiance> list = audianceRepo.findAudienceByMatchDate(matchDate);

        List<BookingInfoAdminResponseDTO> result = new ArrayList();

        int seat = 1;

        for(Audiance a : list)
        {
            BookingInfoAdminResponseDTO dto = new BookingInfoAdminResponseDTO();

            dto.setSeatNumber(seat++);
            dto.setAudianceName(a.getName());
            dto.setGender((a.getGender() == 'M')?"male":"female");
                      
            result.add(dto);
        }

        return result;
	}

	@Override
	public List<Booking> getBookingDetailsByClient(int bookingId) {
		// TODO Auto-generated method stub
		return null;
	}

}
