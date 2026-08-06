package com.lifeinvader.lifeinvader.exception;

public enum ErrorMessage {
    // Friends error messaging
    SELF_FRIEND("You cannot add or remove yourself as a friend!"),
    ALREADY_FRIENDS("The user with ID %d is already in your friends list!"),
    NOT_FRIENDS("The profile with ID %d is not friends with the profile with id %d"),
    FRIEND_NOT_FOUND("The profile with ID %d exists but the requested friend with ID %d does not!"),
    FAILED_TO_ADD_FRIEND("Failed to add friend with ID %d"),
    FAILED_TO_REMOVE_FRIEND("Failed to remove friend with ID %d"),
    FAILED_TO_REMOVE_FRIEND_BECAUSE_NOT_FRIENDS("Failed to remove friend with ID %d as the profile with ID %d is not friends with them already!"),

    // Profile error messaging
    PROFILE_DOES_NOT_EXIST("Requested profile with ID: %d does not exist!"),
    CANNOT_SAVE_PROFILE("Requested profile with ID: %d failed to save properly."),
    CANNOT_DELETE_PROFILE("Requested profile with ID: %d could not be deleted properly."),
    CANNOT_UPDATE_PROFILE("Requested profile with ID: %d could not be updated properly.");


    private final String messageTemplate;

    ErrorMessage(String messageTemplate){
        this.messageTemplate = messageTemplate;
    }

    public String format(Object... args){
        return String.format(this.messageTemplate, args);
    }
}
