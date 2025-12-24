package com.example.GestionLocation.Entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Appartement {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String adresse;
    private int superficie;
    private double loyer;
    private String statut = "LIBRE";
    private String ville;  // CHANGEMENT ICI : String au lieu de relation
    
    @ManyToOne
    private TypeAppartement type;
    
    // Supprimer la relation @ManyToOne avec Ville
    // @ManyToOne
    // private Ville ville;
    
    // Constructeurs
    public Appartement() {}
    
    public Appartement(String adresse, int superficie, double loyer, String ville) {
        this.adresse = adresse;
        this.superficie = superficie;
        this.loyer = loyer;
        this.ville = ville;
    }
    
    // Getters/Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
    
    public int getSuperficie() { return superficie; }
    public void setSuperficie(int superficie) { this.superficie = superficie; }
    
    public double getLoyer() { return loyer; }
    public void setLoyer(double loyer) { this.loyer = loyer; }
    
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
    
    public String getVille() { return ville; }  // NOUVEAU
    public void setVille(String ville) { this.ville = ville; }  // NOUVEAU
    
    public TypeAppartement getType() { return type; }
    public void setType(TypeAppartement type) { this.type = type; }
}