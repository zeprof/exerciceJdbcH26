package com.cal.persistence;

import com.cal.modele.Etudiant;
import com.cal.service.EtudiantDto;

import java.util.HashMap;
import java.util.Map;

public class RepositoryEtudiantMemoire implements RepositoryEtudiant {
    Map<Integer, Etudiant> etudiants = new HashMap<>();

    public void save(Etudiant etudiant) {
        etudiants.put(etudiant.getId(), etudiant);
    }

    @Override
    public EtudiantDto getEtudiant(int id) {
        return new EtudiantDto(etudiants.get(id).getId(), etudiants.get(id).getNom());
    }
}
