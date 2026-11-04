package com.aboulma.service;

import com.aboulma.dao.ICategorieDao;
import com.aboulma.dao.IProduitDao;
import com.aboulma.dto.ProduitDto;
import com.aboulma.entities.Produit;
import com.aboulma.mapper.ProduitMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProduitServiceImpl implements IProduitService {

    private final IProduitDao produitDao;
    private final ICategorieDao categorieDao;

    public ProduitServiceImpl(IProduitDao produitDao, ICategorieDao categorieDao) {
        this.produitDao = produitDao;
        this.categorieDao = categorieDao;
    }

    @Override
    public void save(ProduitDto produitDto) {
        requireDto(produitDto);
        validateCategorie(produitDto.getCategorieId());
        Produit produit = ProduitMapper.toEntity(produitDto);
        produitDao.save(produit);
    }

    @Override
    @Transactional(readOnly = true)
    public ProduitDto findById(Long id) {
        Produit produit = produitDao.findById(requireId(id));
        return ProduitMapper.toDto(produit);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProduitDto> findAll() {
        return ProduitMapper.toDtoList(produitDao.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProduitDto> findByCategorieId(Long categorieId) {
        validateCategorieId(categorieId);
        return ProduitMapper.toDtoList(produitDao.findByCategorieId(categorieId));
    }

    @Override
    public void update(Long id, ProduitDto produitDto) {
        requireDto(produitDto);
        validateCategorie(produitDto.getCategorieId());
        Produit produit = requireExisting(id);
        ProduitMapper.updateEntityFromDto(produitDto, produit);
        produitDao.update(produit);
    }

    @Override
    public void deleteById(Long id) {
        requireExisting(id);
        produitDao.deleteById(id);
    }

    private Produit requireExisting(Long id) {
        Produit produit = produitDao.findById(requireId(id));
        if (produit == null) {
            throw new IllegalArgumentException("Produit introuvable : " + id);
        }
        return produit;
    }

    private void validateCategorie(Long categorieId) {
        if (categorieId != null && categorieDao.findById(categorieId) == null) {
            throw new IllegalArgumentException("Catégorie introuvable : " + categorieId);
        }
    }

    private static Long requireId(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("L'identifiant du produit est obligatoire");
        }
        return id;
    }

    private static void validateCategorieId(Long categorieId) {
        if (categorieId == null) {
            throw new IllegalArgumentException("L'identifiant de la catégorie est obligatoire");
        }
    }

    private static void requireDto(ProduitDto produitDto) {
        if (produitDto == null) {
            throw new IllegalArgumentException("Le produit est obligatoire");
        }
    }
}
