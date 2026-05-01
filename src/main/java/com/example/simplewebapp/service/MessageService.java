package com.example.simplewebapp.service;

import com.example.simplewebapp.model.MessageEntity;
import com.example.simplewebapp.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@SuppressWarnings("null")
public class MessageService {
    
    private final MessageRepository messageRepository;

    @Autowired
    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }
    
    public String getWelcomeMessage() {
        return messageRepository.findById(1L)
                .map(MessageEntity::getContent)
                .orElse("Default Welcome Message from Service (DB empty)!");
    }

    public List<MessageEntity> getAllMessages() {
        return messageRepository.findAll();
    }

    public Optional<MessageEntity> getMessageById(Long id) {
        return messageRepository.findById(id);
    }

    public MessageEntity createMessage(MessageEntity message) {
        return messageRepository.save(message);
    }

    public MessageEntity updateMessage(Long id, MessageEntity newContent) {
        return messageRepository.findById(id).map(message -> {
            message.setContent(newContent.getContent());
            return messageRepository.save(message);
        }).orElseThrow(() -> new RuntimeException("Message not found"));
    }

    public void deleteMessage(Long id) {
        messageRepository.deleteById(id);
    }
}
