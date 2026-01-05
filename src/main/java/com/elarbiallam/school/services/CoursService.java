package com.elarbiallam.school.services;

import com.elarbiallam.school.entities.Cours;
import com.elarbiallam.school.entities.Filiere;
import com.elarbiallam.school.repositories.CoursRepository;
import com.elarbiallam.school.repositories.FiliereRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CoursService {

    private final CoursRepository coursRepository;
    private final FiliereRepository filiereRepository;

    public List<Cours> getAllCours() {
        return coursRepository.findAll();
    }

    public Cours getCoursById(Long id) {
        return coursRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé"));
    }

    public Cours saveCours(Cours cours) {
        return coursRepository.save(cours);
    }

    public void deleteCours(Long id) {
        coursRepository.deleteById(id);
    }

    public void rattacherFiliere(Long coursId, Long filiereId) {
        Cours cours = getCoursById(coursId);
        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new RuntimeException("Filière non trouvée"));

        cours.setFiliere(filiere);
        coursRepository.save(cours);
    }
}