package com.nadia.entreprise.restcontrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.nadia.entreprise.entities.Entreprise;
import com.nadia.entreprise.service.EntrepriseService;


@RestController
@RequestMapping("/api")
@CrossOrigin
public class EntrepriseRESTController {
	@Autowired
	EntrepriseService entrepriseService;
	//@RequestMapping(method = RequestMethod.GET)
	 @GetMapping()
	public List<Entreprise> getAllEntreprise() {
	return entrepriseService.getAllEntreprise();
	}
	 
	//@RequestMapping(value="/{id}",method = RequestMethod.GET)
	 @GetMapping("/{idEnt}")
	 public Entreprise getEntreprisetById(@PathVariable("idEnt") Long id) {
	 return entrepriseService.getEntreprise(id);
	  }
	 
	//@RequestMapping(method = RequestMethod.POST)
	 @PostMapping()
	 public Entreprise createEntreprise(@RequestBody Entreprise entreprise) {
	 return entrepriseService.saveEntreprise(entreprise);
	 }
	 
	//@RequestMapping(method = RequestMethod.PUT)
	 @PutMapping()
	 public Entreprise updateEntreprise(@RequestBody Entreprise entreprise) {
	 return entrepriseService.updateEntreprise(entreprise);
	 }
	 
	 //@RequestMapping(value="/{id}",method = RequestMethod.DELETE)
	 @DeleteMapping("/{idEnt}")
	 public void deleteEntreprise(@PathVariable("idEnt") Long id)
	 {
		 entrepriseService.deleteEntrepriseById(id);
	 }

	 //@RequestMapping(value="/entrsec/{idSec}",method = RequestMethod.GET)
	 @GetMapping("/entsec/{idSec}")
	 public List<Entreprise> getEntrepriseBySecId(@PathVariable("idSec") Long id) {
		 return entrepriseService.findBySecteurIdSec(id);
	 }
	 
	 @RequestMapping(value="/entByName/{nomEnt}",method = RequestMethod.GET)
	 public List<Entreprise> findByNomEntContains(@PathVariable("nomEnt") String nom) {
	 return entrepriseService.findByNomEntContains(nom);
	 }

}
