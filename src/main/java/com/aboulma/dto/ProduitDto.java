package com.aboulma.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProduitDto {

    private Long id;
    private String nom;
    private Double prix;
    private Long categorieId;
}
