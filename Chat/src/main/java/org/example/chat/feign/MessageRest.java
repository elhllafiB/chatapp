package org.example.chat.feign;


import org.example.chat.model.Message;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name= "MESSAGE")
public interface MessageRest {


    @GetMapping("/message")
    public Message getMessage();

    @GetMapping("/message/{id}")
    public Message getMessageById(@PathVariable("id") Long id);
}
