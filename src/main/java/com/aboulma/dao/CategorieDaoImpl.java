package com.aboulma.dao;

import com.aboulma.entities.Categorie;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
@Transactional
public class CategorieDaoImpl implements ICategorieDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(Categorie categorie) {
        entityManager.persist(categorie);
    }
    @Override
    @Transactional(readOnly = true)
    public Categorie findById(Long id) {
        return entityManager.find(Categorie.class, id);
    }
    @Override
    public void deleteById(Long id) {
        Categorie categorie = entityManager.find(Categorie.class, id);
        if (categorie != null) {
            entityManager.remove(categorie);
        }
    }
    @Override
    public void update(Categorie categorie) {
        entityManager.merge(categorie);
    }
    @Override
    @Transactional(readOnly = true)
    public List<Categorie> findAll() {
        return entityManager
                .createQuery("SELECT c FROM Categorie c ORDER BY c.nom", Categorie.class)
                .getResultList();
    }
}
