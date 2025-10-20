package com.example.chatapp.service;

import com.example.chatapp.model.Message;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    public void sendMessage(Message message) throws JsonProcessingException {
        String messageJson = objectMapper.writeValueAsString(message);
        kafkaTemplate.send("chat-ganteng", messageJson);
    }

    @KafkaListener(topics = "chat-ganteng", groupId = "chat-group")
    public void listen(String messageJson) throws JsonProcessingException {
        Message message = objectMapper.readValue(messageJson, Message.class);
        messagingTemplate.convertAndSend("/topic/messages", message);
    }
}