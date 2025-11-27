package com.nadia.entreprise.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nadia.entreprise.entities.Entreprise;
import com.nadia.entreprise.entities.Secteur;
import com.nadia.entreprise.repos.EntrepriseRepository;

@Service
public class EntrepriseServiceImpl implements EntrepriseService{

	
	@Autowired
	EntrepriseRepository entrepriseRepository;
	
	@Override
	public Entreprise saveEntreprise(Entreprise e) {
		return entrepriseRepository.save(e);
	}

	@Override
	public Entreprise updateEntreprise(Entreprise e) {
		return entrepriseRepository.save(e);
	}

	@Override
	public void deleteEntreprise(Entreprise e) {
		entrepriseRepository.delete(e);
	}

	@Override
	public void deleteEntrepriseById(Long idEnt) {
		entrepriseRepository.deleteById(idEnt);
		
	}

	@Override
	public Entreprise getEntreprise(Long idENt) {
		return entrepriseRepository.findById(idENt).get();
	}

	@Override
	public List<Entreprise> getAllEntreprise() {
		return entrepriseRepository.findAll()
;	}

	@Override
	public List<Entreprise> findByNomEnt(String nomEnt) {
		return entrepriseRepository.findByNomEnt(nomEnt);
	}

	@Override
	public List<Entreprise> findByNomEntContains(String nomEnt) {
		return entrepriseRepository.findByNomEntContains(nomEnt);
	}

	@Override
	public List<Entreprise> findByChiffreAff(String nomEnt, Double chiffreAff) {
		return entrepriseRepository.findByChiffreAff(nomEnt,chiffreAff);
	}

	@Override
	public List<Entreprise> findBySecteur(Secteur secteur) {
		return entrepriseRepository.findBySecteur(secteur);
	}

	@Override
	public List<Entreprise> findBySecteurIdSec(Long id) {
		return entrepriseRepository.findBySecteurIdSec(id);
	}

	@Override
	public List<Entreprise> findByOrderByNomEntAsc() {
		return entrepriseRepository.findByOrderByNomEntAsc();
	}

	@Override
	public List<Entreprise> trierEntreprisesNomsChiffre() {
		return entrepriseRepository.trierEntreprisesNomsChiffre();
	}

}
