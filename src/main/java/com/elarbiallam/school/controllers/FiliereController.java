package com.elarbiallam.school.controllers;

import com.elarbiallam.school.entities.Filiere;
import com.elarbiallam.school.repositories.CoursRepository;
import com.elarbiallam.school.repositories.EleveRepository;
import com.elarbiallam.school.services.FiliereService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/filieres")
@RequiredArgsConstructor
public class FiliereController {

    private final FiliereService filiereService;
    private final EleveRepository eleveRepository;
    private final CoursRepository coursRepository;

    @GetMapping
    public String listFilieres(Model model) {
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "filieres/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("filiere", new Filiere());
        return "filieres/form";
    }

    @GetMapping("/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        Filiere filiere = filiereService.getFiliereById(id);
        model.addAttribute("filiere", filiere);
        model.addAttribute("eleves", eleveRepository.findByFiliereId(id));
        model.addAttribute("cours", coursRepository.findByFiliereId(id));
        return "filieres/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("filiere", filiereService.getFiliereById(id));
        return "filieres/form";
    }

    @PostMapping
    public String saveFiliere(@ModelAttribute Filiere filiere) {
        filiereService.saveFiliere(filiere);
        return "redirect:/filieres";
    }

    @GetMapping("/{id}/delete")
    public String deleteFiliere(@PathVariable Long id) {
        filiereService.deleteFiliere(id);
        return "redirect:/filieres";
    }
}