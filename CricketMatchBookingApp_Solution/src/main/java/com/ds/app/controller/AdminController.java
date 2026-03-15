package com.ds.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ds.app.dto.BookingInfoAdminResponseDTO;
import com.ds.app.entity.CricketMatch;
import com.ds.app.service.IBookingService;
import com.ds.app.service.ICricketMatchService;

@RestController
@RequestMapping("/ipl/admin")
public class AdminController {
	
	@Autowired
	ICricketMatchService matchService;
	
	@Autowired
	IBookingService bookingService;
	
	public AdminController() {
		System.out.println("Admin Controller");
	}

	@PostMapping("/match")
	public ResponseEntity<?> saveMatch(@RequestBody CricketMatch match)throws Exception{
		if(match !=null)
		{
			String output = matchService.saveNewMatch(match);
			return new ResponseEntity<String>(output,HttpStatus.OK);
		}
		else
		{
			return  new ResponseEntity<String>("Wrong Input",HttpStatus.BAD_REQUEST);
		}
	}
	
	
	@GetMapping("/match")
	public ResponseEntity<?> viewAudienceByMatchDate(@RequestParam("matchdate") String matchDate) {

	    List<BookingInfoAdminResponseDTO> list =
	            bookingService.getAudianceDetailsByMatch(matchDate);

	    return new ResponseEntity<>(list, HttpStatus.OK);
	}
	
	
}
