package com.example.userService.service;

import com.example.userService.entity.User;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Service;
import org.springframework.mail.javamail.JavaMailSender;


@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendActivationEmail(User user){
        String activationUrl = "http://localhost:8080/api/auth/activate?code=" + user.getActivationCode();

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Activation de votre compte");
        message.setText("Bonjour " + user.getUsername() + ",\n\n" +
                "Merci de vous être inscrit. Veuillez activer votre compte avec ce lien : \n" +
                activationUrl + "\n\n" +
                "Cordialement,\nL’équipe");

        mailSender.send(message);
    }

}
