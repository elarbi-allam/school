package com.elarbiallam.school.repositories;

import com.elarbiallam.school.entities.DossierAdministratif;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DossierAdministratifRepository extends JpaRepository<DossierAdministratif, Long> {
}