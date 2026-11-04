package com.aboulma.dao;

import com.aboulma.entities.Categorie;

import java.util.List;

public interface ICategorieDao {
    void save(Categorie categorie);
    Categorie findById(Long id);
    void deleteById(Long id);
    void update(Categorie categorie);
    List<Categorie> findAll();
}
