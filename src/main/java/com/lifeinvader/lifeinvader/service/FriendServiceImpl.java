package com.lifeinvader.lifeinvader.service;

import com.lifeinvader.lifeinvader.repository.FriendRepository;
import com.lifeinvader.lifeinvader.repository.ProfileRepository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.lifeinvader.lifeinvader.model.Friends;
import com.lifeinvader.lifeinvader.model.Profile;

import org.springframework.stereotype.Service;

@Service
public class FriendServiceImpl implements FriendService {
    private final FriendRepository friendRepository;
    private final ProfileRepository profileRepository;

    /**
     * {@inheritDoc}
     */
    public FriendServiceImpl(FriendRepository friendRepository, ProfileRepository profileRepository) {
        this.friendRepository = friendRepository;
        this.profileRepository = profileRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<Friends> getFriendsList(Long profileId) {
        Profile owner = profileRepository.findById(profileId).orElseThrow(() -> new RuntimeException("Profile cannot be found!"));

        return owner.getFriends();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Friends> getFriendById(Long id) {
        return friendRepository.findById(id);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void addFriend(Long profileId, Long friendId){
        Profile owner = profileRepository.findById(profileId).orElseThrow(() -> new RuntimeException("Profile with id: " + profileId + " cannot be found!"));
        Profile friend = profileRepository.findById(friendId).orElseThrow(() -> new RuntimeException("Friend with id: " + friendId + " for the profile with id: " + profileId + " could not be found!"))
    }
}
