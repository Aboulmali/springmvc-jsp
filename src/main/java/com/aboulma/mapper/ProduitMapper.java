package com.aboulma.mapper;

import com.aboulma.dto.ProduitDto;
import com.aboulma.entities.Categorie;
import com.aboulma.entities.Produit;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProduitMapper {
    // 1. Entité -> DTO (pour la lecture/affichage)
    public static ProduitDto toDto(Produit produit) {
        if (produit == null) {
            return null;
        }
        Long categorieId = produit.getCategorie() == null
                ? null
                : produit.getCategorie().getId();
        return new ProduitDto(produit.getId(), produit.getNom(), produit.getPrix(), categorieId);
    }

    // 2. DTO -> Entité (pour la création)
    public static Produit toEntity(ProduitDto produitDto) {
        if (produitDto == null) {
            return null;
        }
        Produit produit = new Produit();
        produit.setId(produitDto.getId());
        produit.setNom(produitDto.getNom());
        produit.setPrix(produitDto.getPrix());

        if (produitDto.getCategorieId() != null) {
            Categorie categorie = new Categorie();
            categorie.setId(produitDto.getCategorieId());
            produit.setCategorie(categorie);
        }
        return produit;
    }
    // 3. DTO -> Entité (pour la mise à jour)
    public static void updateEntityFromDto(ProduitDto produitDto, Produit produit) {
        if (produitDto == null || produit == null) {
            return;
        }
        produit.setNom(produitDto.getNom());
        produit.setPrix(produitDto.getPrix());

        if (produitDto.getCategorieId() != null) {
            Categorie categorie = new Categorie();
            categorie.setId(produitDto.getCategorieId());
            produit.setCategorie(categorie);
        } else {
            produit.setCategorie(null);
        }
    }
    // 4. Convertit une liste d'Entités en liste de DTOs
    public static List<ProduitDto> toDtoList(List<Produit> produits) {
        if (produits == null) {
            return null;
        }
        return produits.stream()
                .map(ProduitMapper::toDto)
                .collect(Collectors.toList());
    }
}
