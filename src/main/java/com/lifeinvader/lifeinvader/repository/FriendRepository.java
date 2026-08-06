package com.lifeinvader.lifeinvader.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lifeinvader.lifeinvader.model.Friends;

@Repository
public interface FriendRepository extends JpaRepository<Friends, Long>{
    
}
