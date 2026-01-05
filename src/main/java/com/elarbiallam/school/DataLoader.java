package com.elarbiallam.school;

import com.elarbiallam.school.entities.Cours;
import com.elarbiallam.school.entities.Eleve;
import com.elarbiallam.school.entities.Filiere;
import com.elarbiallam.school.services.CoursService;
import com.elarbiallam.school.services.EleveService;
import com.elarbiallam.school.services.FiliereService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final FiliereService filiereService;
    private final CoursService coursService;
    private final EleveService eleveService;

    @Override
    public void run(String... args) {
        // Créer des filières
        Filiere info = Filiere.builder()
                .code("INFO")
                .nom("Informatique")
                .build();
        info = filiereService.saveFiliere(info);

        Filiere math = Filiere.builder()
                .code("MATH")
                .nom("Mathématiques")
                .build();
        math = filiereService.saveFiliere(math);

        Filiere phys = Filiere.builder()
                .code("PHYS")
                .nom("Physique")
                .build();
        phys = filiereService.saveFiliere(phys);

        // Créer des cours
        Cours cours1 = Cours.builder()
                .code("CS101")
                .intitule("Introduction à la programmation")
                .build();
        cours1 = coursService.saveCours(cours1);
        coursService.rattacherFiliere(cours1.getId(), info.getId());

        Cours cours2 = Cours.builder()
                .code("CS201")
                .intitule("Structures de données")
                .build();
        cours2 = coursService.saveCours(cours2);
        coursService.rattacherFiliere(cours2.getId(), info.getId());

        Cours cours3 = Cours.builder()
                .code("MATH101")
                .intitule("Algèbre linéaire")
                .build();
        cours3 = coursService.saveCours(cours3);
        coursService.rattacherFiliere(cours3.getId(), math.getId());

        // Créer des élèves
        Eleve eleve1 = Eleve.builder()
                .nom("ALLAM")
                .prenom("ELARBI")
                .build();
        eleve1 = eleveService.saveEleve(eleve1);
        eleveService.affecterFiliere(eleve1.getId(), info.getId());
        eleveService.inscrireCours(eleve1.getId(), cours1.getId());
        eleveService.inscrireCours(eleve1.getId(), cours2.getId());

        Eleve eleve2 = Eleve.builder()
                .nom("ALLAM")
                .prenom("ELARBITO")
                .build();
        eleve2 = eleveService.saveEleve(eleve2);
        eleveService.affecterFiliere(eleve2.getId(), math.getId());
        eleveService.inscrireCours(eleve2.getId(), cours3.getId());

        Eleve eleve3 = Eleve.builder()
                .nom("ALLAM")
                .prenom("ELARBINHO")
                .build();
        eleve3 = eleveService.saveEleve(eleve3);
        eleveService.affecterFiliere(eleve3.getId(), info.getId());
        eleveService.inscrireCours(eleve3.getId(), cours1.getId());

        System.out.println("===== Données de test chargées avec succès =====");
    }
}