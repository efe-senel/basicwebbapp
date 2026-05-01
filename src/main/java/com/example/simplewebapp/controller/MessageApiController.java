package com.example.simplewebapp.controller;

import com.example.simplewebapp.model.MessageEntity;
import com.example.simplewebapp.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageApiController {

    private final MessageService messageService;

    @Autowired
    public MessageApiController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping
    public List<MessageEntity> getAllMessages() {
        return messageService.getAllMessages();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MessageEntity> getMessageById(@PathVariable Long id) {
        return messageService.getMessageById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public MessageEntity createMessage(@RequestBody MessageEntity message) {
        return messageService.createMessage(message);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MessageEntity> updateMessage(@PathVariable Long id, @RequestBody MessageEntity message) {
        try {
            return ResponseEntity.ok(messageService.updateMessage(id, message));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable Long id) {
        messageService.deleteMessage(id);
        return ResponseEntity.noContent().build();
    }
}
