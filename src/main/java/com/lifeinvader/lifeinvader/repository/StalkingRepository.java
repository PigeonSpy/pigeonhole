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
    @Query("SELECT s.stalker FROM Stalking WHERE s.stalkee = :stalkee")
    List<Profile> findStalkersByStalkee(@Param("stalkee") Profile stalkee);

    @Query("SELECT s.stalkee FROM Stalking WHERE s.stalker = :stalker")
    List<Profile> findStalkeesByStalker(@Param("stalker") Profile stalker);

    @Query("SELECT s FROM Stalking WHERE s.stalker = :stalker AND s.stalkee = :stalkee")
    Optional<Stalking> findByStalkerAndStalkee(Profile stalker, Profile stalkee);
}
