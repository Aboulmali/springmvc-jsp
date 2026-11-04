package com.aboulma.controller;

import com.aboulma.dto.ProduitDto;
import com.aboulma.service.ICategorieService;
import com.aboulma.service.IProduitService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/produits")
public class ProduitController {

    private final IProduitService produitService;
    private final ICategorieService categorieService;

    public ProduitController(IProduitService produitService, ICategorieService categorieService) {
        this.produitService = produitService;
        this.categorieService = categorieService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("produits", produitService.findAll());
        model.addAttribute("categories", categorieService.findAll());
        model.addAttribute("produit", new ProduitDto());
        return "produits";
    }

    @PostMapping
    public String create(@ModelAttribute("produit") ProduitDto produit,
                         RedirectAttributes redirectAttributes) {
        if (produit.getNom() == null || produit.getNom().trim().isEmpty()
                || produit.getPrix() == null || produit.getPrix() < 0
                || produit.getCategorieId() == null) {
            redirectAttributes.addFlashAttribute("error",
                    "Le nom, le prix et la catégorie sont obligatoires.");
            return "redirect:/produits";
        }

        produit.setNom(produit.getNom().trim());
        produitService.save(produit);
        redirectAttributes.addFlashAttribute("success", "Produit ajouté avec succès.");
        return "redirect:/produits";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("produit", produitService.findById(id));
        model.addAttribute("categories", categorieService.findAll());
        return "produit-edit";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @ModelAttribute("produit") ProduitDto produit,
                         RedirectAttributes redirectAttributes) {
        if (produit.getNom() == null || produit.getNom().trim().isEmpty()
                || produit.getPrix() == null || produit.getPrix() < 0
                || produit.getCategorieId() == null) {
            redirectAttributes.addFlashAttribute("error",
                    "Le nom, le prix et la catégorie sont obligatoires.");
            return "redirect:/produits/" + id + "/edit";
        }

        produit.setNom(produit.getNom().trim());
        produitService.update(id, produit);
        redirectAttributes.addFlashAttribute("success", "Produit modifié avec succès.");
        return "redirect:/produits";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        produitService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Produit supprimé avec succès.");
        return "redirect:/produits";
    }
}
