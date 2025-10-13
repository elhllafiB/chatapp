package org.example.message.controller;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.message.DTO.MessageDTO;
import org.example.message.DTO.msgDTO;
import org.example.message.Service.MessageService;
import org.example.message.entity.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping("/message")
@NoArgsConstructor
@Getter
@Setter
public class MessageController {

    @Autowired
    private MessageService messageService;






//
//    @GetMapping("/message")
//    public List<msgDTO> index(@RequestBody Integer sender , @RequestBody Integer receiver) {
//
//
//        List<Message> msg = messageService.AllMessages(sender ,receiver );
//      try(){
//
//      }catch ()
//    }




    // 🔹 Afficher la page HTML Thymeleaf
    @GetMapping("/tes")
    public String showTestP() {

        return "testMessage"; // 🔸 nom du fichier HTML sans extension
    }


    // 🔹 1. Afficher la page Thymeleaf
    @GetMapping("/test")
    public String showTestPage(Model model) {
        model.addAttribute("messageDTO", new MessageDTO());
        return "testMessage"; // le fichier testMessage.html dans templates/
    }

    // 🔹 2. Envoyer le message (appelé par le formulaire HTML)
    @PostMapping("/send")
    public String sendMessage(@ModelAttribute("messageDTO") MessageDTO messageDTO, Model model) {
        Message msg = messageService.sendMessage(
                messageDTO.getSenderId(),
                messageDTO.getReceiverId(),
                messageDTO.getContent()
        );

        model.addAttribute("success", "✅ Message envoyé avec succès !");
        model.addAttribute("sentMessage", msg);
        return "testMessage"; // on reste sur la même page après envoi
    }




    // 🔹 Envoyer un message (POST à partir du formulaire Thymeleaf)
//    @PostMapping("/send")
//    public String sendMessage(@RequestBody MessageDTO messageDTO, Model model) {
//        Message msg = messageService.sendMessage(
//                messageDTO.getSenderId(),
//                messageDTO.getReceiverId(),
//                messageDTO.getContent()
//        );
//
//        model.addAttribute("success", "Message envoyé avec succès !");
//        model.addAttribute("sentMessage", msg);
//        return "testMessage"; // on reste sur la même page après envoi
//    }



}









