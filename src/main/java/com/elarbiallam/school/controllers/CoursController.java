package com.elarbiallam.school.controllers;

import com.elarbiallam.school.entities.Cours;
import com.elarbiallam.school.services.CoursService;
import com.elarbiallam.school.services.FiliereService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cours")
@RequiredArgsConstructor
public class CoursController {

    private final CoursService coursService;
    private final FiliereService filiereService;

    @GetMapping
    public String listCours(Model model) {
        model.addAttribute("coursList", coursService.getAllCours());
        return "cours/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("cours", new Cours());
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "cours/form";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("cours", coursService.getCoursById(id));
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "cours/form";
    }

    @PostMapping
    public String saveCours(@ModelAttribute Cours cours,
                            @RequestParam(required = false) Long filiereId) {
        Cours savedCours = coursService.saveCours(cours);

        if (filiereId != null) {
            coursService.rattacherFiliere(savedCours.getId(), filiereId);
        }

        return "redirect:/cours";
    }

    @GetMapping("/{id}/delete")
    public String deleteCours(@PathVariable Long id) {
        coursService.deleteCours(id);
        return "redirect:/cours";
    }
}