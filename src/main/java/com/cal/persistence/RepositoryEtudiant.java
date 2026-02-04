package com.cal.persistence;

import com.cal.modele.Etudiant;
import com.cal.service.EtudiantDto;

public interface RepositoryEtudiant {
    void save(Etudiant etudiant);
    EtudiantDto getEtudiant(int id);
}
