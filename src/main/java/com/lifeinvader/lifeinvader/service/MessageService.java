package com.lifeinvader.lifeinvader.service;

import com.lifeinvader.lifeinvader.model.Messages;

public interface MessageService {
    /**
     * Add a message given the message content
     * @param message
     * @return the added message
     */
    Messages addMessage(Messages msg);
    
    /**
     * Get a message by the supplied id
     * @param id the message id
     */
    Messages getMessageById(Long id);

    /**
     * Remove a message by its id
     * @param id the message id
     */
    void removeMessageById(Long id);

    /**
     * Update the content of a message
     * @param id the message to update
     * @param img the updated content
     * @return the updated message
     */
    Messages updateMessage(Long id, Messages msg);
}
