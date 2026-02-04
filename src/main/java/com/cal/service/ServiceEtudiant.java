package com.cal.service;

import com.cal.modele.Etudiant;
import com.cal.persistence.RepositoryEtudiant;

public class ServiceEtudiant {
    private final RepositoryEtudiant repository;

    public ServiceEtudiant(RepositoryEtudiant repository) {
        this.repository = repository;
    }

    public void createEtudiant(int id, String nom) {
        repository.save(new Etudiant(id, nom));
    }

    public EtudiantDto getEtudiant(int id) {
        return repository.getEtudiant(id);

    }
}
