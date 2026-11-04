package com.aboulma.mapper;

import com.aboulma.dto.CategorieDto;
import com.aboulma.entities.Categorie;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CategorieMapper {

    private CategorieMapper() {
        // Private constructor to prevent instantiation
    }
    // 1. Entité -> DTO (pour la lecture/affichage)
    public static CategorieDto toDto(Categorie categorie) {
        if (categorie == null) {
            return null;
        }
        return new CategorieDto(categorie.getId(), categorie.getNom());
    }
    // 2. DTO -> Entité (pour la création)
    public static Categorie toEntity(CategorieDto categorieDto) {
        if (categorieDto == null) {
            return null;
        }
        Categorie categorie = new Categorie();
        categorie.setId(categorieDto.getId());
        categorie.setNom(categorieDto.getNom());
        return categorie;
    }
    // 3. Mise à jour d'une entité à partir d'un DTO
    public static void updateEntityFromDto(CategorieDto categorieDto, Categorie categorie) {
        if (categorieDto == null || categorie == null) {
            return;
        }
        categorie.setNom(categorieDto.getNom());
    }

    // 4. Convertit une liste d'Entités en liste de DTOs
    public static List<CategorieDto> toDtoList(List<Categorie> categories) {
        if (categories == null || categories.isEmpty()) {
            return Collections.emptyList();
        }
        return categories.stream()
                .map(CategorieMapper::toDto)
                .toList();
    }
}
