package com.cal.presentation;

import com.cal.TcpServer;
import com.cal.persistence.RepositoryEtudiant;
import com.cal.service.ServiceEtudiant;

import java.sql.SQLException;

public class MainEtudiant {
    static void main() throws SQLException {
        // Setup, configuration
        TcpServer.startTcpServer();
        RepositoryEtudiant repository = new RepositoryEtudiant();
        ServiceEtudiant service = new ServiceEtudiant(repository);

        // Presentations
        service.createEtudiant(1, "Loic");
    }
}
