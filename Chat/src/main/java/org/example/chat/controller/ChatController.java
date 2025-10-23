package org.example.chat.controller;

import org.example.chat.repository.ChatRepository;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chats")
public class ChatController {

    private final ChatRepository chatRepo;

    public ChatController(ChatRepository chatRepo) {
        this.chatRepo = chatRepo;
    }


    @GetMapping("/exists")
    public ResponseEntity<Void> chatExistsBetween(
            @RequestParam("user1") Long user1Id,
            @RequestParam("user2") Long user2Id) {

        boolean exists = chatRepo.chatExistsBetween(user1Id, user2Id);
        if (exists) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }



}
