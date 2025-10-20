package com.example.chatapp.controller;

import com.example.chatapp.model.Message;
import com.example.chatapp.service.KafkaService;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class IndexController {
    @Autowired
    private KafkaService kafkaService;

    @GetMapping("/")
    public String getIndex(Model model) {
        return "index";
    }

    @PostMapping("/send")
    public String sendMessage(@RequestParam("message") String content) throws JsonProcessingException {
        Message message = new Message("User", content);
        kafkaService.sendMessage(message);
        return "redirect:/";
    }
}