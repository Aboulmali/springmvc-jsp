package com.aboulma.dao;

import com.aboulma.entities.Produit;

import java.util.List;

public interface IProduitDao {
    void save(Produit produit);
    Produit findById(Long id);
    void update(Produit produit);
    void deleteById(Long id);
    List<Produit> findAll();
    List<Produit> findByCategorieId(Long categorieId);
}
