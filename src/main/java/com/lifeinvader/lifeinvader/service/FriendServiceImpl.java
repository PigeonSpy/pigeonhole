package com.lifeinvader.lifeinvader.service;

import com.lifeinvader.lifeinvader.repository.FriendRepository;
import com.lifeinvader.lifeinvader.repository.ProfileRepository;
import com.lifeinvader.lifeinvader.exception.ErrorMessage;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.lifeinvader.lifeinvader.model.Friends;
import com.lifeinvader.lifeinvader.model.Profile;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        Profile owner = profileRepository.findById(profileId).orElseThrow(() -> new RuntimeException(
            ErrorMessage.PROFILE_DOES_NOT_EXIST.format(profileId)
        ));

        return owner.getFriends();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Profile> getFriendById(Long friendId) {
        Optional<Profile> friend = Optional.of(profileRepository.findById(friendId).orElseThrow(() -> new RuntimeException(
            ErrorMessage.PROFILE_DOES_NOT_EXIST.format(friendId))
        ));
        return friend;
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isFriend(Long profileId, Long friendId){
        Profile owner = profileRepository.findById(profileId).orElseThrow(() -> new RuntimeException(
            ErrorMessage.PROFILE_DOES_NOT_EXIST.format(profileId)
        ));

        if (owner == null) return false;

        return owner.getFriends().stream()
                .anyMatch(f -> f.getFriend().getMemberId() == friendId);
    }
    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void addFriend(Long profileId, Long friendId){
        if (profileId == friendId){
            throw new IllegalArgumentException(
                ErrorMessage.SELF_FRIEND.format()
            );
        }
        Profile owner = profileRepository.findById(profileId).orElseThrow(() -> new RuntimeException(
            ErrorMessage.PROFILE_DOES_NOT_EXIST.format(profileId)
        ));
        Profile friend = profileRepository.findById(friendId).orElseThrow(() -> new RuntimeException(
            ErrorMessage.FRIEND_NOT_FOUND.format(profileId, friendId)
        ));

        if (isFriend(profileId, friendId)){
            throw new IllegalStateException(
                ErrorMessage.ALREADY_FRIENDS.format(profileId, friendId)
            );
        }

        Friends friendship = new Friends();
        friendship.setFriend(friend);
        friendship.setFriend_of(owner);

        friendRepository.save(friendship);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void removeFriend(Long profileId, Long friendId){
        if (profileId == friendId){
            throw new IllegalArgumentException(
                ErrorMessage.SELF_FRIEND.format()
            );
        }
        Profile owner = profileRepository.findById(profileId).orElseThrow(() -> new RuntimeException(
            ErrorMessage.PROFILE_DOES_NOT_EXIST.format(profileId)
        ));

        Friends friendshipToDelete = owner.getFriends().stream()
            .filter(f -> f.getFriend().getMemberId() == friendId)
            .findFirst()
            .orElseThrow(() -> new RuntimeException(
                ErrorMessage.FAILED_TO_REMOVE_FRIEND_BECAUSE_NOT_FRIENDS.format(friendId, profileId)
            )
        );
        
        friendRepository.delete(friendshipToDelete);
    }
}
