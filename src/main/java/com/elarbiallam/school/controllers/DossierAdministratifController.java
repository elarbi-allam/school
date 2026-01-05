package com.elarbiallam.school.controllers;

import com.elarbiallam.school.repositories.DossierAdministratifRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dossiers")
@RequiredArgsConstructor
public class DossierAdministratifController {

    private final DossierAdministratifRepository dossierRepository;

    @GetMapping
    public String listDossiers(Model model) {
        model.addAttribute("dossiers", dossierRepository.findAll());
        return "dossiers/list";
    }
}