package com.example.spring_web_db.dao;

import org.springframework.data.jpa.repository.JpaRepository; // no need to worry about writing queries ... it has all in JpaRepository !!!
import org.springframework.stereotype.Repository;

import com.example.spring_web_db.bean.FlightBean;

@Repository
public interface FlightDao extends JpaRepository<FlightBean, Integer>{
	
}
