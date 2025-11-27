package com.nadia.entreprise.repos;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.nadia.entreprise.entities.Entreprise;
import com.nadia.entreprise.entities.Secteur;

@RepositoryRestResource(path = "rest")

public interface EntrepriseRepository extends JpaRepository<Entreprise, Long> {
	
	List<Entreprise> findByNomEnt(String nomEnt);
	List<Entreprise> findByNomEntContains(String nomEnt);
	
	/*@Query("select e from Entreprise e where e.nomEnt like %?1 and e.chiffreAff > ?2")
	List<Entreprise> findByChiffreAff (String nomEnt, Double chiffreAff);*/
	
	@Query("select e from Entreprise e where e.nomEnt LIKE CONCAT('%', :nomEnt, '%') AND e.chiffreAff > :chiffreAff")
	List<Entreprise> findByChiffreAff(String nomEnt, Double chiffreAff);
	
	@Query("select e from Entreprise e where e.secteur = ?1")
	List<Entreprise> findBySecteur (Secteur secteur);
	
	List<Entreprise> findBySecteurIdSec(Long idSec);
	
	List<Entreprise> findByOrderByNomEntAsc();
	
	@Query("select e from Entreprise e order by e.nomEnt ASC, e.chiffreAff DESC")
	List<Entreprise> trierEntreprisesNomsChiffre ();

}
