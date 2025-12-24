package com.example.GestionLocation.controllers;

import com.example.GestionLocation.Entities.TypeAppartement;
import com.example.GestionLocation.repositories.TypeAppartementRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/types")
public class TypeAppartementController {
    
    private final TypeAppartementRepository repo;
    
    public TypeAppartementController(TypeAppartementRepository repo) {
        this.repo = repo;
    }
    
    @PostMapping
    public TypeAppartement create(@RequestBody TypeAppartement t) {
        return repo.save(t);
    }
    
    @GetMapping
    public List<TypeAppartement> getAll() {
        return repo.findAll();
    }
    
    @GetMapping("/{id}")
    public TypeAppartement getById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }
    
    @PutMapping("/{id}")
    public TypeAppartement update(@PathVariable Long id, @RequestBody TypeAppartement t) {
        t.setId(id);
        return repo.save(t);
    }
    
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
