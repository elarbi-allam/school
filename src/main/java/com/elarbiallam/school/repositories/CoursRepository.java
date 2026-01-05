package com.elarbiallam.school.repositories;

import com.elarbiallam.school.entities.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {
    List<Cours> findByFiliereId(Long filiereId);
}