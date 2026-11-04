package com.aboulma;

import com.aboulma.config.JpaConfig;
import com.aboulma.dto.CategorieDto;
import com.aboulma.dto.ProduitDto;
import com.aboulma.service.ICategorieService;
import com.aboulma.service.IProduitService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Pres {
    public static void main(String[] args) {
        // 1. Initialisation du conteneur Spring à partir de votre configuration
        ApplicationContext context =new AnnotationConfigApplicationContext(JpaConfig.class);
        // 2. Récupération du bean CategorieServiceImpl et ProductServiceImpl depuis le conteneur
        ICategorieService categorieService = context.getBean(ICategorieService.class);
        IProduitService produitService = context.getBean(IProduitService.class);
        try {
            System.out.println("Ajout d'une catégorie...");
           /* CategorieDto categorieDto = CategorieDto.builder()
                    .nom("Technologie")
                    .build();
            categorieDto = categorieService.save(categorieDto);
            System.out.println("Catégorie ajoutée avec succès.");
            System.out.println("Ajout d'un produit...");
            ProduitDto produitDto = ProduitDto.builder()
                    .nom("Ordinateur Portable")
                    .prix(1200.00)
                    .categorieId(categorieDto.getId())
                    .build();
            produitService.save(produitDto);
            System.out.println("Produit ajouté avec succès.");*/
            System.out.println("Liste des produits :");
            for (ProduitDto produit : produitService.findAll()) {
                System.out.println(produit);
            }
            System.out.println("Liste des catégories :");
            for (CategorieDto categorie : categorieService.findAll()) {
                System.out.println(categorie);
            }
            System.out.println("Fin de la liste.");
        } catch (Exception e) {
            System.err.println("Erreur lors de l'ajout du produit : " + e.getMessage());
        }

    }
}
