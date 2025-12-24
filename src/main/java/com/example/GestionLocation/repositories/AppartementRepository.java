package com.example.GestionLocation.repositories;

import com.example.GestionLocation.Entities.Appartement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppartementRepository extends JpaRepository<Appartement, Long> {
	List<Appartement> findByTypeIdAndVilleAndSuperficieGreaterThanEqual(
		    Long typeId, String ville, int superficie);
    List<Appartement> findByStatut(String statut);
}