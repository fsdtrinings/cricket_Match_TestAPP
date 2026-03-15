package com.ds.app.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ds.app.entity.CricketMatch;
import com.ds.app.repository.ICricketMatchRepository;
import com.ds.app.service.ICricketMatchService;

@Service
public class CricketMatchServiceImpl implements ICricketMatchService {

	@Autowired
	ICricketMatchRepository matchRepo;
	
	@Override
	public String saveNewMatch(CricketMatch cricketMatch) throws Exception {
		CricketMatch savedMatch = matchRepo.save(cricketMatch);
		return savedMatch.toString();
	}

	@Override
	public List<String> getUpcomingMatch(String filterdate) {
		// TODO Auto-generated method stub
		return null;
	}

}
