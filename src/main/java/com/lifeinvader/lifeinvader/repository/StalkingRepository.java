package com.lifeinvader.lifeinvader.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.lifeinvader.lifeinvader.model.Profile;
import com.lifeinvader.lifeinvader.model.Stalking;

@Repository
public interface StalkingRepository extends JpaRepository<Stalking, Long>{
    @Query("SELECT s.stalker FROM Stalking s WHERE s.stalkee.id = :stalkeeId")
    List<Profile> findStalkersByStalkee(@Param("stalkeeId") Long stalkeeId);

    @Query("SELECT s.stalkee FROM Stalking s WHERE s.stalker.id = :stalkerId")
    List<Profile> findStalkeesByStalker(@Param("stalkerId") Long stalkerId);

    @Query("SELECT s FROM Stalking s WHERE s.stalker.id = :stalkerId AND s.stalkee.id = :stalkeeId")
    Optional<Stalking> findByStalkerAndStalkee(@Param("stalkerId") Long stalker, @Param("stalkeeId") Long stalkee);
}
