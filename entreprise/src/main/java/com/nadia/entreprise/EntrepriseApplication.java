package com.nadia.entreprise;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import com.nadia.entreprise.entities.Entreprise;
import com.nadia.entreprise.entities.Secteur;

@SpringBootApplication
public class EntrepriseApplication implements  CommandLineRunner{

	@Autowired
	private RepositoryRestConfiguration repositoryRestConfiguration;
	
	public static void main(String[] args) {
		SpringApplication.run(EntrepriseApplication.class, args);
		}
	
	@Override
	public void run(String... args) throws Exception {
		repositoryRestConfiguration.exposeIdsFor(Entreprise.class,Secteur.class);
	}


}
