package com.example.GestionLocation.Entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class TypeAppartement {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nom;
    
    @OneToMany(mappedBy = "type")
    private List<Appartement> appartements;
    
    // Constructeurs
    public TypeAppartement() {}
    
    public TypeAppartement(String nom) {
        this.nom = nom;
    }
    
    // Getters/Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
}