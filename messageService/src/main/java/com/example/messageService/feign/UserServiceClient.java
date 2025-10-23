package com.example.messageService.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "userService", url = "http://localhost:8884")
public interface UserServiceClient {
    @GetMapping("/{id}/exists")
    Boolean userExists(@PathVariable("id") Long userId);
}

