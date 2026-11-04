package com.aboulma.dao;

import com.aboulma.entities.Produit;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
@Transactional
public class ProduitDaoImpl implements IProduitDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(Produit produit) {
        entityManager.persist(produit);
    }
    @Override
    @Transactional(readOnly = true)
    public Produit findById(Long id) {
        return entityManager.find(Produit.class, id);
    }
    @Override
    public void update(Produit produit) {
        entityManager.merge(produit);
    }
    @Override
    public void deleteById(Long id) {
        Produit produit = entityManager.find(Produit.class, id);
        if (produit != null) {
            entityManager.remove(produit);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Produit> findAll() {
        return entityManager
                .createQuery("SELECT p FROM Produit p ORDER BY p.nom", Produit.class)
                .getResultList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Produit> findByCategorieId(Long categorieId) {
        return entityManager
                .createQuery(
                        "SELECT p FROM Produit p WHERE p.categorie.id = :categorieId ORDER BY p.nom",
                        Produit.class)
                .setParameter("categorieId", categorieId)
                .getResultList();
    }
}
