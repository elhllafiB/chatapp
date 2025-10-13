package org.example.message.Service;

import org.example.message.Repository.MessageRepository;
import org.example.message.entity.Message;
import org.example.message.feign.MessageRestUser;
import org.example.message.model.Utilisateur;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class MessageService {

    @Autowired
    private MessageRepository repository;

    @Autowired
    private MessageRestUser userRestClient;


    // ✅ MÉTHODE OPTIMISÉE POUR ENVOYER UN MESSAGE
    public Message sendMessage(Integer senderId, Integer receiverId, String content) {


        System.out.println("l id du sender:"+receiverId);
        System.out.println("l id du sender:"+senderId);
        // 1. Valider que les utilisateurs existent
        Utilisateur sender = userRestClient.getUtilisateur(senderId);
        Utilisateur receiver = userRestClient.getUtilisateur(receiverId);

        System.out.println("l id du sender:"+senderId);

        if (sender == null) {
            throw new RuntimeException("Expéditeur non trouvé avec ID: " + senderId);
        }
        if (receiver == null) {
            throw new RuntimeException("Destinataire non trouvé avec ID: " + receiverId);
        }

        // 2. Créer et sauvegarder le message
        Message message = new Message();
        message.setSenderId(senderId);
        message.setReceiverId(receiverId);
        message.setContent(content);
        message.setTimestamp(new Date());
        message.setIsRead(false);

        // 3. Ajouter les infos utilisateurs (transient)
        message.setSenderUser(sender);
        message.setReceiverUser(receiver);

        // 4. Sauvegarder en base
        return repository.save(message);
    }



    public List<Message> AllMessages(Integer senderId, Integer receiverId) throws Exception {
        return repository.findAll();
    }






}
