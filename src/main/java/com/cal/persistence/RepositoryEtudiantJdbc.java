package com.cal.persistence;

import com.cal.JDBCclass;
import com.cal.modele.Etudiant;
import com.cal.service.EtudiantDto;

public class RepositoryEtudiantJdbc implements RepositoryEtudiant {
    public void save(Etudiant etudiant) {
        JDBCclass.insertEtudiant(etudiant);
    }

    @Override
    public EtudiantDto getEtudiant(int id) {
        return null;
    }
}
