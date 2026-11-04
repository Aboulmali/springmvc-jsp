package com.aboulma.service;

import com.aboulma.dto.ProduitDto;

import java.util.List;

public interface IProduitService {

    void save(ProduitDto produitDto);

    ProduitDto findById(Long id);

    List<ProduitDto> findAll();

    List<ProduitDto> findByCategorieId(Long categorieId);

    void update(Long id, ProduitDto produitDto);

    void deleteById(Long id);
}
