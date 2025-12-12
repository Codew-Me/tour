package com.tourguide.service;

import com.tourguide.model.ContactMessage;
import com.tourguide.repository.ContactMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ContactMessageService {
    
    @Autowired
    private ContactMessageRepository contactMessageRepository;

    // Create contact message
    public ContactMessage createContactMessage(ContactMessage message) {
        // Validate required fields
        if (message.getName() == null || message.getName().trim().isEmpty()) {
            throw new RuntimeException("Name is required");
        }
        if (message.getEmail() == null || message.getEmail().trim().isEmpty()) {
            throw new RuntimeException("Email is required");
        }
        if (message.getSubject() == null || message.getSubject().trim().isEmpty()) {
            throw new RuntimeException("Subject is required");
        }
        if (message.getMessage() == null || message.getMessage().trim().isEmpty()) {
            throw new RuntimeException("Message is required");
        }
        
        // Validate email format
        if (!message.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new RuntimeException("Invalid email format");
        }
        
        // Validate message length (minimum 10 characters for meaningful messages)
        if (message.getMessage().trim().length() < 10) {
            throw new RuntimeException("Message must be at least 10 characters long");
        }
        
        return contactMessageRepository.save(message);
    }

    // Get all messages
    public List<ContactMessage> getAllMessages() {
        return contactMessageRepository.findByOrderByCreatedAtDesc();
    }

    // Get message by ID
    public Optional<ContactMessage> getMessageById(Long id) {
        return contactMessageRepository.findById(id);
    }

    // Mark as read
    public ContactMessage markAsRead(Long id) {
        ContactMessage message = contactMessageRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Message not found"));
        message.setStatus("READ");
        return contactMessageRepository.save(message);
    }

    // Mark as replied
    public ContactMessage markAsReplied(Long id) {
        ContactMessage message = contactMessageRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Message not found"));
        message.setStatus("REPLIED");
        message.setRepliedAt(LocalDateTime.now());
        return contactMessageRepository.save(message);
    }

    // Delete message
    public void deleteMessage(Long id) {
        contactMessageRepository.deleteById(id);
    }
}

