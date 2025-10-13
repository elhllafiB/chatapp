package com.example.demo.controller;


import com.example.demo.entity.Utilisateur;
import com.example.demo.service.Userservice;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
@NoArgsConstructor
@Getter
@Setter
public class Controlleruser {

    @Autowired
    private Userservice service;
//@RequestBody
//@PathVariable

    public Controlleruser(Userservice user) {
        this.service = user;
    }


    @PostMapping
    public Utilisateur adduser(@RequestBody Utilisateur user) {
        return service.create(user);
    }

    @GetMapping
    public List<Utilisateur> getuser() {
       return service.findAll();
    }

    //Elle te permet de contrôler tout dans la réponse, pas seulement le corps :
    //Le corps (body) → les données que tu renvoies (ex : un objet JSON, une chaîne…)
    //Le code HTTP (status code) → 200, 404, 500, etc.
    //Les headers → informations supplémentaires (ex : type de contenu, autorisations…)
    @GetMapping("/{id}")
    public ResponseEntity<Utilisateur> getuserid(@PathVariable int id) {

        Optional<Utilisateur> user = service.findById(id);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());

        }else{
            return ResponseEntity.notFound().build();
        }
    }

//    @PutMapping("/{id}")
//    public ResponseEntity<Utilisateur> update(@PathVariable Integer id, @RequestBody Utilisateur p) {
//        Utilisateur updated = service.update(id, p);
//        if (updated == null) return ResponseEntity.notFound().build();
//        return ResponseEntity.ok(updated);
//    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id ) {
        service.delete(id);
        return ResponseEntity.noContent().build();

    }


}
