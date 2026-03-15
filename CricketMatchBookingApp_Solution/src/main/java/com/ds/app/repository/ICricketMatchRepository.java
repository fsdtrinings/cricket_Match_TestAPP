package com.ds.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ds.app.entity.CricketMatch;

@Repository
public interface ICricketMatchRepository extends JpaRepository<CricketMatch, Integer>{

}
