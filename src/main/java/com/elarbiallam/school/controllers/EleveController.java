package com.elarbiallam.school.controllers;

import com.elarbiallam.school.entities.Eleve;
import com.elarbiallam.school.services.CoursService;
import com.elarbiallam.school.services.EleveService;
import com.elarbiallam.school.services.FiliereService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/eleves")
@RequiredArgsConstructor
public class EleveController {

    private final EleveService eleveService;
    private final FiliereService filiereService;
    private final CoursService coursService;

    @GetMapping
    public String listEleves(Model model) {
        model.addAttribute("eleves", eleveService.getAllEleves());
        return "eleves/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("eleve", new Eleve());
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "eleves/form";
    }

    @GetMapping("/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        Eleve eleve = eleveService.getEleveById(id);
        model.addAttribute("eleve", eleve);
        model.addAttribute("availableCours", coursService.getAllCours());
        return "eleves/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("eleve", eleveService.getEleveById(id));
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "eleves/form";
    }

    @PostMapping
    public String saveEleve(@ModelAttribute Eleve eleve,
                            @RequestParam(required = false) Long filiereId) {
        Eleve savedEleve = eleveService.saveEleve(eleve);

        if (filiereId != null) {
            eleveService.affecterFiliere(savedEleve.getId(), filiereId);
        }

        return "redirect:/eleves";
    }

    @GetMapping("/{id}/delete")
    public String deleteEleve(@PathVariable Long id) {
        eleveService.deleteEleve(id);
        return "redirect:/eleves";
    }

    @PostMapping("/{eleveId}/cours/{coursId}")
    public String inscrireCours(@PathVariable Long eleveId,
                                @PathVariable Long coursId) {
        eleveService.inscrireCours(eleveId, coursId);
        return "redirect:/eleves/" + eleveId;
    }

    @GetMapping("/{eleveId}/cours/{coursId}/delete")
    public String desinscrireCours(@PathVariable Long eleveId,
                                   @PathVariable Long coursId) {
        eleveService.desinscrireCours(eleveId, coursId);
        return "redirect:/eleves/" + eleveId;
    }
}