package com.DB.demo;

import com.DB.demo.Entites.Tracker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface Repository extends JpaRepository<Tracker,Integer>{

}
