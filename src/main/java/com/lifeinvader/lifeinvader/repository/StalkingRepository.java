package com.lifeinvader.lifeinvader.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lifeinvader.lifeinvader.model.Stalking;

@Repository
public interface StalkingRepository extends JpaRepository<Stalking, Long>{
    
}
