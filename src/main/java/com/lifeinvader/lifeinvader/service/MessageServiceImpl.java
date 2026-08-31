package com.lifeinvader.lifeinvader.service;

import com.lifeinvader.lifeinvader.service.MessageService;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lifeinvader.lifeinvader.exception.ErrorMessage;
import com.lifeinvader.lifeinvader.model.Messages;
import com.lifeinvader.lifeinvader.repository.MessageRepository;

@Service
public class MessageServiceImpl implements MessageService {
    private MessageRepository messageRepository;

    public MessageServiceImpl(MessageRepository messageRepository){
        this.messageRepository = messageRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public Messages addMessage(Messages msg){
        if (msg != null){
            if (msg.getMessage() != null){
                messageRepository.save(msg);
                return msg;
            }
        }
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Messages getMessageById(Long id){
        Optional<Messages> found = messageRepository.findById(id);
        if (!found.isPresent()){
            throw new RuntimeException(ErrorMessage.MESSAGE_DOES_NOT_EXIST.format(id));
        }

        return found.get();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void removeMessageById(Long id){
        Optional<Messages> found = messageRepository.findById(id);
        if (!found.isPresent()){
            throw new RuntimeException(ErrorMessage.CANNOT_DELETE_MESSAGE.format(id) + " because of error: " + ErrorMessage.MESSAGE_DOES_NOT_EXIST.format(id));
        }

        messageRepository.delete(found.get());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public Messages updateMessage(Long id, Messages msg){
        Optional<Messages> found = messageRepository.findById(id);
        if (!found.isPresent()){
            throw new RuntimeException(ErrorMessage.CANNOT_UPDATE_MESSAGE.format(id) + " because of error: " + ErrorMessage.MESSAGE_DOES_NOT_EXIST.format(id));
        }

        Messages foundMsg = found.get();
        foundMsg.setId(msg.getId());
        foundMsg.setLikes(msg.getLikes());
        foundMsg.setMessage(msg.getMessage());

        // Message profile and time cannot be changed!
        foundMsg.setProfile(msg.getProfile());
        foundMsg.setTime(msg.getTime());

        return messageRepository.save(foundMsg);
    }
}
