package com.fstm.jpa.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Table(name = "produits")
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PRODUIT")
    Integer id;

    @Column(name = "NOM_PRODUIT")
    String nom;

    Double prix;

    // Constructeur sans arguments
    public Produit() {}

    // Constructeur avec tous les arguments
    public Produit(Integer id, String nom, Double prix) {
        this.id = id;
        this.nom = nom;
        this.prix = prix;
    }
    
    @Override
    public String toString() {
        return "Produit(id=" + id + ", nom=" + nom + ", prix=" + prix + ")";
    }
}