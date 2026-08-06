package com.lifeinvader.lifeinvader.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.lifeinvader.lifeinvader.model.Friends;
import com.lifeinvader.lifeinvader.model.Profile;

public interface FriendService {
    /**
     * Get the list of friends from a profile
     * @param profileId the id of the profile to get the friends of
     * @return the list of friends
     */
    Set<Friends> getFriendsList(Long profileId);

    /**
     * Get a friend by their ID
     * @param id the id of the friend
     * @return returns the profile of the friend
     */
    Optional<Profile> getFriendById(Long id);

    /**
     * Add a friend to a profile
     * @param profileId the profile to add the friend to
     * @param friendId the friend to add to the profile
     */
    void addFriend(Long profileId, Long friendId);

    /**
     * Remove a friend from a profile
     * @param profileId the profile to remove the friend from
     * @param friendId the id of the friend to remove
     */
    void removeFriend(Long profileId, Long friendId);
    
    /**
     * Check whether a friendship exists between two profiles
     * @param profileId the id of the profile
     * @param friendId the id of the other profile
     * @return whether the friendship exists or not
     */
    boolean isFriend(Long profileId, Long friendId);
}
