package com.nadia.entreprise;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.nadia.entreprise.entities.Entreprise;
import com.nadia.entreprise.entities.Secteur;
import com.nadia.entreprise.repos.EntrepriseRepository;

@SpringBootTest
class EntrepriseApplicationTests {

    @Autowired
    private EntrepriseRepository entrepriseRepository;

    // ------------------ CREATE ------------------
    @Test
    public void testCreateEntreprise() {
      
        Entreprise entr = new Entreprise("Apple", 900.0, new Date(), "apple@gmail.com");
        entrepriseRepository.save(entr);
    }

    // ------------------ READ ------------------
    @Test
    public void testFindEntreprise() {
        Entreprise e = entrepriseRepository.findById(1L).orElse(null);
        System.out.println(e);
    }

    @Test
    public void testListerTousEntreprise() {
        List<Entreprise> entr = entrepriseRepository.findAll();
        for (Entreprise e : entr) {
            System.out.println(e);
        }
    }

    @Test
    public void testFindEntrepriseByNom() {
        List<Entreprise> entr = entrepriseRepository.findByNomEnt("TunisAir");
        for (Entreprise e : entr) {
            System.out.println(e);
        }
    }

    @Test
    public void testFindEntrepriseByNomContains() {
        List<Entreprise> entr = entrepriseRepository.findByNomEntContains("T");
        for (Entreprise e : entr) {
            System.out.println(e);
        }
    }

    @Test
    public void findByChiffreAffaire() {
        List<Entreprise> entr = entrepriseRepository.findByChiffreAff("TunisAir", 100.0);
        for (Entreprise e : entr) {
            System.out.println(e);
        }
    }

    @Test
    public void findBySecteurEntreprise() {
        Secteur sec = new Secteur();
        sec.setIdSec(1L); 
        List<Entreprise> entr = entrepriseRepository.findBySecteur(sec);
        for (Entreprise e : entr) {
            System.out.println(e);
        }
    }

    @Test
    public void findByIdSecteur() {
        List<Entreprise> entr = entrepriseRepository.findBySecteurIdSec(2L);
        for (Entreprise e : entr) {
            System.out.println(e);
        }
    }

    @Test
    public void testfindByOrderByNomEntrepriseAsc() {
        List<Entreprise> entr = entrepriseRepository.findByOrderByNomEntAsc();
        for (Entreprise e : entr) {
            System.out.println(e);
        }
    }

    @Test
    public void trierEntreprisesByNomsChiffre() {
        List<Entreprise> entr = entrepriseRepository.trierEntreprisesNomsChiffre();
        for (Entreprise e : entr) {
            System.out.println(e);
        }
    }

    // ------------------ UPDATE ------------------
    @Test
    public void testUpdateEntreprise() {
        Entreprise e = entrepriseRepository.findById(1L).orElse(null);
        if (e != null) {
            e.setChiffreAff(850.2);
            entrepriseRepository.save(e);
        }
    }

    // ------------------ DELETE ------------------
    @Test
    public void testDeleteEntreprise() {
        entrepriseRepository.deleteById(1L);
    }
}
