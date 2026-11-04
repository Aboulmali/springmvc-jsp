package com.aboulma.service;

import com.aboulma.dao.ICategorieDao;
import com.aboulma.dto.CategorieDto;
import com.aboulma.entities.Categorie;
import com.aboulma.mapper.CategorieMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CategorieServiceImpl implements ICategorieService {

    private final ICategorieDao categorieDao;

    public CategorieServiceImpl(ICategorieDao categorieDao) {
        this.categorieDao = categorieDao;
    }

    @Override
    public CategorieDto save(CategorieDto categorieDto) {
        requireDto(categorieDto);
        Categorie categorie = CategorieMapper.toEntity(categorieDto);
        categorieDao.save(categorie);
        categorieDto.setId(categorie.getId());
        return categorieDto;
    }

    @Override
    @Transactional(readOnly = true)
    public CategorieDto findById(Long id) {
        Categorie categorie = categorieDao.findById(requireId(id));
        return CategorieMapper.toDto(categorie);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategorieDto> findAll() {
        return CategorieMapper.toDtoList(categorieDao.findAll());
    }

    @Override
    public void update(Long id, CategorieDto categorieDto) {
        requireDto(categorieDto);
        Categorie categorie = requireExisting(id);
        CategorieMapper.updateEntityFromDto(categorieDto, categorie);
        categorieDao.update(categorie);
    }

    @Override
    public void deleteById(Long id) {
        requireExisting(id);
        categorieDao.deleteById(id);
    }

    private Categorie requireExisting(Long id) {
        Categorie categorie = categorieDao.findById(requireId(id));
        if (categorie == null) {
            throw new IllegalArgumentException("Catégorie introuvable : " + id);
        }
        return categorie;
    }

    private static Long requireId(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("L'identifiant de la catégorie est obligatoire");
        }
        return id;
    }

    private static void requireDto(CategorieDto categorieDto) {
        if (categorieDto == null) {
            throw new IllegalArgumentException("La catégorie est obligatoire");
        }
    }
}
