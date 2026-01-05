package com.elarbiallam.school.services;

import com.elarbiallam.school.entities.Cours;
import com.elarbiallam.school.entities.DossierAdministratif;
import com.elarbiallam.school.entities.Eleve;
import com.elarbiallam.school.entities.Filiere;
import com.elarbiallam.school.repositories.CoursRepository;
import com.elarbiallam.school.repositories.DossierAdministratifRepository;
import com.elarbiallam.school.repositories.EleveRepository;
import com.elarbiallam.school.repositories.FiliereRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EleveService {

    private final EleveRepository eleveRepository;
    private final FiliereRepository filiereRepository;
    private final CoursRepository coursRepository;
    private final DossierAdministratifRepository dossierRepository;

    public List<Eleve> getAllEleves() {
        return eleveRepository.findAll();
    }

    public Eleve getEleveById(Long id) {
        return eleveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Élève non trouvé"));
    }

    public Eleve saveEleve(Eleve eleve) {
        Eleve savedEleve = eleveRepository.save(eleve);

        if (savedEleve.getDossierAdministratif() == null) {
            createDossierAdministratif(savedEleve);
        }

        return savedEleve;
    }

    public void deleteEleve(Long id) {
        eleveRepository.deleteById(id);
    }

    public void affecterFiliere(Long eleveId, Long filiereId) {
        Eleve eleve = getEleveById(eleveId);
        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new RuntimeException("Filière non trouvée"));

        eleve.setFiliere(filiere);
        eleveRepository.save(eleve);

        if (eleve.getDossierAdministratif() != null) {
            updateNumeroInscription(eleve);
        }
    }

    public void inscrireCours(Long eleveId, Long coursId) {
        Eleve eleve = getEleveById(eleveId);
        Cours cours = coursRepository.findById(coursId)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé"));

        eleve.addCours(cours);
        eleveRepository.save(eleve);
    }

    public void desinscrireCours(Long eleveId, Long coursId) {
        Eleve eleve = getEleveById(eleveId);
        Cours cours = coursRepository.findById(coursId)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé"));

        eleve.removeCours(cours);
        eleveRepository.save(eleve);
    }

    private void createDossierAdministratif(Eleve eleve) {
        DossierAdministratif dossier = DossierAdministratif.builder()
                .eleve(eleve)
                .dateCreation(LocalDate.now())
                .numeroInscription(generateNumeroInscription(eleve))
                .build();

        dossier = dossierRepository.save(dossier);
        eleve.setDossierAdministratif(dossier);
    }

    private void updateNumeroInscription(Eleve eleve) {
        DossierAdministratif dossier = eleve.getDossierAdministratif();
        dossier.setNumeroInscription(generateNumeroInscription(eleve));
        dossierRepository.save(dossier);
    }

    private String generateNumeroInscription(Eleve eleve) {
        String filiereCode = eleve.getFiliere() != null ?
                eleve.getFiliere().getCode() : "NONE";
        int annee = LocalDate.now().getYear();
        Long eleveId = eleve.getId();

        return String.format("%s-%d-%d", filiereCode, annee, eleveId);
    }
}