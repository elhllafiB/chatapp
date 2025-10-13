package com.example.demo.service;


import com.example.demo.entity.Utilisateur;
import com.example.demo.repository.UtilisateurRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Userservice {


    @Autowired
    private UtilisateurRepository userR;

    public Utilisateur create(Utilisateur u) {
        return userR.save(u);
    }

    public List<Utilisateur> findAll() {
        return userR.findAll();
    }

    public Optional<Utilisateur> findById(Integer id) {
        return userR.findById(id);
    }

    public void delete(Integer id) {
        userR.deleteById(id);
    }


//    public Utilisateur update( Integer id, Utilisateur p) {
//        if (!userR.existsById(id)) {
//            return null; // ou throw new RuntimeException("Personne non trouvée");
//        }
//        p.setId(id);
//        return userR.save(p);
//    }

    //Si l’ID existe déjà, Spring Data JPA met à jour l’enregistrement existant.
    //Si l’ID n’existe pas, Spring Data JPA créerait une nouvelle personne (mais ici on a déjà vérifié


}
