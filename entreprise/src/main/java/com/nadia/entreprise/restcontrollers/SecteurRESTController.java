package com.nadia.entreprise.restcontrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.nadia.entreprise.entities.Secteur;
import com.nadia.entreprise.repos.SecteurRepository;


@RestController
@RequestMapping("/api/sec")
@CrossOrigin("*")

public class SecteurRESTController {
	@Autowired
	SecteurRepository secteurRepository;
	
	@RequestMapping(method=RequestMethod.GET)
	public List<Secteur> getAllSecteur()
	{
		return secteurRepository.findAll();
	}
	
	@RequestMapping(value="/{idSec}",method = RequestMethod.GET)
	public Secteur getSecteurById(@PathVariable("idSec") Long id) {
		return secteurRepository.findById(id).get();
	}
	
}