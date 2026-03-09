package com.fstm.jpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.fstm.jpa.entities.Produit;
import com.fstm.jpa.repositories.ProduitsRepository;

@SpringBootApplication
public class Application implements CommandLineRunner {

    @Autowired
    private ProduitsRepository produitsRepository;

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        // Etape 29 - Enregistrer et afficher
    	produitsRepository.save(new Produit(null, "TCL", 23.00));
    	produitsRepository.save(new Produit(null, "Samsung", 23.00));

        produitsRepository.findAll().forEach(p->{
            System.out.println(p.toString());
        });

        // Etape 31 - Chercher par id
        System.out.println("***************************");
        Produit produit = produitsRepository.findById(5).get();
        System.out.println("produit trouvé: "+ produit.toString());

        // Etape 33 - Recherche par nom
        System.out.println("Recherche par nom ***************************");
        produitsRepository.findByNomContains("de").forEach(p->{
            System.out.println(p.toString());
        });

        // Etape 34 - Recherche par prix
        System.out.println("Recherche par prix ***************************");
        produitsRepository.findByPrix(10.00).forEach(p->{
            System.out.println(p.toString());
        });

        // Etape 35 - Recherche double critères
        System.out.println("Recherche par double criteres ***************************");
        produitsRepository.findByNomContainsAndPrix("p",10.00).forEach(p->{
            System.out.println(p.toString());
        });

        // Etape 37 - Supprimer
        produitsRepository.deleteById(9);
    }
}