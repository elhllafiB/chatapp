package com.example.messageService.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

//check if the chat exists : communicate with the chat service
@FeignClient(name = "Chat", url = "http://localhost:8883")
public interface ChatServiceClient {
    @GetMapping("/chats/exists")
    Boolean chatExistsBetween(@RequestParam("user1") Long user1Id,
                              @RequestParam("user2") Long user2Id);
}
