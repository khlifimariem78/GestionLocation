package com.example.GestionLocation.controllers;

import com.example.GestionLocation.Entities.Utilisateur;
import com.example.GestionLocation.repositories.UtilisateurRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
public class UtilisateurController {
    
    private final UtilisateurRepository repo;
    
    public UtilisateurController(UtilisateurRepository repo) {
        this.repo = repo;
    }
    
    @PostMapping
    public Utilisateur create(@RequestBody Utilisateur u) {
        return repo.save(u);
    }
    
    @GetMapping
    public List<Utilisateur> getAll() {
        return repo.findAll();
    }
    
    @GetMapping("/{id}")
    public Utilisateur getById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }
    
    @PutMapping("/{id}")
    public Utilisateur update(@PathVariable Long id, @RequestBody Utilisateur u) {
        u.setId(id);
        return repo.save(u);
    }
    
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
