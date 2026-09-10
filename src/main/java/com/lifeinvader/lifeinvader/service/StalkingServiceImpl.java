package com.lifeinvader.lifeinvader.service;

import com.lifeinvader.lifeinvader.repository.ProfileRepository;
import com.lifeinvader.lifeinvader.repository.StalkingRepository;
import com.lifeinvader.lifeinvader.service.ProfileService;

import java.util.List;
import java.util.Optional;

import com.lifeinvader.lifeinvader.exception.ErrorMessage;
import com.lifeinvader.lifeinvader.model.Profile;
import com.lifeinvader.lifeinvader.model.Stalking;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StalkingServiceImpl implements StalkingService {
    private final ProfileRepository profileRepository;
    private final StalkingRepository stalkingRepository;

    /**
     * {@inheritDoc}
     */
    public StalkingServiceImpl(StalkingRepository stalkingRepository, ProfileRepository profileRepository) {
        this.stalkingRepository = stalkingRepository;
        this.profileRepository = profileRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void stalkProfile(Profile stalker, Profile stalkee){
        Optional<Profile> stalkerProfile = profileRepository.findById(stalker.getMemberId());

        if (!stalkerProfile.isPresent()){
            throw new RuntimeException(ErrorMessage.CANNOT_STALK.format(stalkee.getMemberId()) + " Due to the following error: " + ErrorMessage.PROFILE_DOES_NOT_EXIST.format(stalker.getMemberId()));
        }

        Optional<Profile> stalkeeProfile = profileRepository.findById(stalkee.getMemberId());

        if (!stalkeeProfile.isPresent()){
            throw new RuntimeException(ErrorMessage.CANNOT_STALK.format(stalkee.getMemberId()) + " Due to the following error: " + ErrorMessage.PROFILE_DOES_NOT_EXIST.format(stalkee.getMemberId()));
        }

        Stalking stalking = new Stalking();
        stalking.setStalker(stalkerProfile.get());
        stalking.setStalkee(stalkeeProfile.get());

        stalkingRepository.save(stalking);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Profile> getStalkers(Profile subject){
        Optional<Profile> subjectFound = profileRepository.findById(subject.getMemberId());

        if (!subjectFound.isPresent()){
            throw new RuntimeException(ErrorMessage.PROFILE_DOES_NOT_EXIST.format(subject.getMemberId()));
        }

        return stalkingRepository.findStalkersByStalkee(subject.getMemberId());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Profile> getStalking(Profile subject){
        Optional<Profile> subjectFound = profileRepository.findById(subject.getMemberId());

        if (!subjectFound.isPresent()){
            throw new RuntimeException(ErrorMessage.PROFILE_DOES_NOT_EXIST.format(subject.getMemberId()));
        }

        return stalkingRepository.findStalkeesByStalker(subject.getMemberId());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void unstalkProfile(Profile stalker, Profile stalkee){
        Optional<Profile> stalkerFound = profileRepository.findById(stalker.getMemberId());

        if (!stalkerFound.isPresent()){
            throw new RuntimeException(ErrorMessage.PROFILE_DOES_NOT_EXIST.format(stalker.getMemberId()));
        }

        Optional<Profile> stalkeeFound = profileRepository.findById(stalkee.getMemberId());

        if (!stalkeeFound.isPresent()){
            throw new RuntimeException(ErrorMessage.PROFILE_DOES_NOT_EXIST.format(stalkee.getMemberId()));
        }

        Optional<Stalking> stalking = stalkingRepository.findByStalkerAndStalkee(stalkerFound.get().getMemberId(), stalkeeFound.get().getMemberId());
        
        if (!stalking.isPresent()){
            throw new RuntimeException(ErrorMessage.CANNOT_UNSTALK_WHEN_NOT_STALKING.format(stalker.getMemberId()));
        }

        stalkingRepository.delete(stalking.get());
    }
}
