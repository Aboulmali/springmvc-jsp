package com.aboulma.controller;

import com.aboulma.dto.CategorieDto;
import com.aboulma.service.ICategorieService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categories")
public class CategorieController {

    private final ICategorieService categorieService;

    public CategorieController(ICategorieService categorieService) {
        this.categorieService = categorieService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("categories", categorieService.findAll());
        model.addAttribute("categorie", new CategorieDto());
        return "categories";
    }

    @PostMapping
    public String create(@ModelAttribute("categorie") CategorieDto categorie,
                         RedirectAttributes redirectAttributes) {
        if (categorie.getNom() == null || categorie.getNom().trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Le nom de la catégorie est obligatoire.");
            return "redirect:/categories";
        }

        categorie.setNom(categorie.getNom().trim());
        categorieService.save(categorie);
        redirectAttributes.addFlashAttribute("success", "Catégorie ajoutée avec succès.");
        return "redirect:/categories";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("categorie", categorieService.findById(id));
        return "categorie-edit";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @ModelAttribute("categorie") CategorieDto categorie,
                         RedirectAttributes redirectAttributes) {
        if (categorie.getNom() == null || categorie.getNom().trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Le nom de la catégorie est obligatoire.");
            return "redirect:/categories/" + id + "/edit";
        }

        categorie.setNom(categorie.getNom().trim());
        categorieService.update(id, categorie);
        redirectAttributes.addFlashAttribute("success", "Catégorie modifiée avec succès.");
        return "redirect:/categories";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        categorieService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Catégorie supprimée avec succès.");
        return "redirect:/categories";
    }
}
