package com.lifeinvader.lifeinvader.service;

import java.util.List;

import com.lifeinvader.lifeinvader.model.Profile;
import com.lifeinvader.lifeinvader.model.Stalking;

public interface StalkingService {
    /**
     * Stalk a profile
     * @param stalker the profile that is stalking
     * @param stalkee the profile to stalk
     */
    void stalkProfile(Profile stalker, Profile stalkee);
    
    /**
     * Unstalk a profile
     * @param stalker the profile that should stop stalking
     * @param stalkee the profile that the stalker should stop stalking
     */
    void unstalkProfile(Profile stalker, Profile stalkee);

    /**
     * Get all the stalkers of a profile
     * @param profile the profile to check against
     */
    List<Profile> getStalkers(Profile profile);

    /**
     * Get all the profiles the current one is stalking
     * @param profile the profile to check against
     */
    List<Profile> getStalking(Profile profile);
}
