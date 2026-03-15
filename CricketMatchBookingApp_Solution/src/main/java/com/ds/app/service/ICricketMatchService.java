package com.ds.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ds.app.entity.CricketMatch;

@Service
public interface ICricketMatchService {
	
	
	public String saveNewMatch(CricketMatch cricketMatch)throws Exception;
	public List<String> getUpcomingMatch(String filterdate); 

}
