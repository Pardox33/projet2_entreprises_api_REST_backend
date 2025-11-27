package com.nadia.entreprise.entities;

import java.util.Date;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Entreprise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEnt;

    private String nomEnt;
    private double chiffreAff;
    private Date dateCreation;
    private String emailEnt;

    @ManyToOne(optional=true)
    private Secteur secteur;

    public Entreprise() {
        super();
    }
    
    public Entreprise(String nomEnt, double chiffreAff, Date dateCreation, String emailEnt) {
		super();
		this.nomEnt = nomEnt;
		this.chiffreAff = chiffreAff;
		this.dateCreation = dateCreation;
		this.emailEnt = emailEnt;
	}



	public double getChiffreAff() {
		return chiffreAff;
	}


	public void setChiffreAff(double chiffreAff) {
		this.chiffreAff = chiffreAff;
	}


	public String getEmailEnt() {
		return emailEnt;
	}


	public void setEmailEnt(String emailEnt) {
		this.emailEnt = emailEnt;
	}
   
    public Long getIdEnt() {
        return idEnt;
    }

    public void setIdEnt(Long idEnt) {
        this.idEnt = idEnt;
    }

    public String getNomEnt() {
        return nomEnt;
    }

    public void setNomEnt(String nomEnt) {
        this.nomEnt = nomEnt;
    }


   
    public Date getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Date dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Secteur getSecteur() {
        return secteur;
    }

    public void setSecteur(Secteur secteur) {
        this.secteur = secteur;
    }

    @Override
    public String toString() {
        return "Entreprise [idEnt=" + idEnt + ", nomEnt=" + nomEnt + ", chiffreAff=" + chiffreAff + ", dateCreation="
                + dateCreation + ", emailEnt=" + emailEnt +"]";
    }



	

    
    
}

