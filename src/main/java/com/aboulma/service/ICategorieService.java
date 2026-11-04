package com.aboulma.service;

import com.aboulma.dto.CategorieDto;

import java.util.List;

public interface ICategorieService {

    CategorieDto save(CategorieDto categorieDto);

    CategorieDto findById(Long id);

    List<CategorieDto> findAll();

    void update(Long id, CategorieDto categorieDto);

    void deleteById(Long id);
}
