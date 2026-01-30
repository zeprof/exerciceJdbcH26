package com.cal.service;

import com.cal.modele.Etudiant;
import com.cal.persistence.RepositoryEtudiant;

public class ServiceEtudiant {
    private final RepositoryEtudiant repository;

    public ServiceEtudiant(RepositoryEtudiant repository) {
        this.repository = repository;
    }

    public void createEtudiant(long id, String studentName) {
        Etudiant etudiant = new Etudiant(id, studentName);
        repository.save(etudiant);
    }
}
