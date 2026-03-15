package com.ds.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ds.app.entity.Audiance;

@Repository
public interface IAudianceRepository extends JpaRepository<Audiance, Integer> {

	String jpql = " SELECT a FROM Audiance a WHERE a.booking.match.dateOfMatch = :matchDate";
	
	@Query(value = jpql)
	List<Audiance> findAudienceByMatchDate(String matchDate);
}
