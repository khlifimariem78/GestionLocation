
   
package com.example.GestionLocation.controllers;

import com.example.GestionLocation.Entities.Appartement;
import com.example.GestionLocation.repositories.AppartementRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/appartements")
public class AppartementController {
    
    private final AppartementRepository repo;
    
    public AppartementController(AppartementRepository repo) {
        this.repo = repo;
    }
    
    @PostMapping
    public Appartement create(@RequestBody Appartement a) {
        return repo.save(a);
    }
    
    @GetMapping
    public List<Appartement> getAll() {
        return repo.findAll();
    }
    
    @GetMapping("/{id}")
    public Appartement getById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }
    
    @PutMapping("/{id}")
    public Appartement update(@PathVariable Long id, @RequestBody Appartement a) {
        a.setId(id);
        return repo.save(a);
    }
    
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
    
    @GetMapping("/recherche")
    public List<Appartement> recherche(
            @RequestParam Long typeId,
            @RequestParam String ville,      
            @RequestParam int superficie) {

        return repo.findByTypeIdAndVilleAndSuperficieGreaterThanEqual(
                typeId, ville, superficie);}
    
    @GetMapping("/libres")
    public List<Appartement> getLibres() {
        return repo.findByStatut("LIBRE");
    }
    
   
}