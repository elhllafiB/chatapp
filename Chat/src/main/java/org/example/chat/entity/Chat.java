package org.example.chat.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.example.chat.model.Message;
import org.example.chat.model.Utilisateur;

import java.util.List;

@Entity
public class Chat {

    @Id

    private  Integer chatid;
//    private List<Utilisateur> users ;
//    private List<Message> messages ;


//
//    // 🔹 Constructeur vide (nécessaire pour frameworks comme Hibernate, Jackson, etc.)
//    public Chat() {
//    }
//
//    // 🔹 Constructeur avec tous les attributs
//    public Chat(Integer chatid, List<Utilisateur> users, List<Message> messages) {
//        this.chatid = chatid;
//        this.users = users;
//        this.messages = messages;
//    }
//
//    // 🔹 Getters et Setters
//    public Integer getChatid() {
//        return chatid;
//    }
//
//    public void setChatid(Integer chatid) {
//        this.chatid = chatid;
//    }
//
//    public List<Utilisateur> getUsers() {
//        return users;
//    }
//
//    public void setUsers(List<Utilisateur> users) {
//        this.users = users;
//    }
//
//    public List<Message> getMessages() {
//        return messages;
//    }
//
//    public void setMessages(List<Message> messages) {
//        this.messages = messages;
//    }
//
//    // 🔹 Optionnel : toString() pratique pour affichage et debug
//    @Override
//    public String toString() {
//        return "Chat{" +
//                "chatid=" + chatid +
//                ", users=" + users +
//                ", messages=" + messages +
//                '}';
//    }

}
