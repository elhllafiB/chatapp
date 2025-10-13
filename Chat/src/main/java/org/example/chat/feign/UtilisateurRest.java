package org.example.chat.feign;


import org.example.chat.model.Utilisateur;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "DEMO" , url = "http://localhost:8888")
public interface UtilisateurRest {


    @GetMapping("/users/{id}")
    Utilisateur getUtilisateur(@PathVariable("id") Integer id);

    @GetMapping("/users")
    List<Utilisateur> getUtilisateurs();
}
