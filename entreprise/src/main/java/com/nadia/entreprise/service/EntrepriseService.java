package com.nadia.entreprise.service;

import java.util.List;

import com.nadia.entreprise.entities.Entreprise;
import com.nadia.entreprise.entities.Secteur;

public interface EntrepriseService {
	Entreprise saveEntreprise(Entreprise e);
	Entreprise updateEntreprise(Entreprise e);
	void deleteEntreprise(Entreprise e);
	void deleteEntrepriseById(Long id);
	Entreprise getEntreprise(Long id);
	List<Entreprise> getAllEntreprise();
	
	List<Entreprise> findByNomEnt(String nomEnt);
	List<Entreprise> findByNomEntContains(String nomEnt);
	List<Entreprise> findByChiffreAff (String nomEnt, Double chiffreAff);
	List<Entreprise> findBySecteur (Secteur secteur);
	List<Entreprise> findBySecteurIdSec(Long id);
	List<Entreprise> findByOrderByNomEntAsc();
	List<Entreprise> trierEntreprisesNomsChiffre();
	
}
