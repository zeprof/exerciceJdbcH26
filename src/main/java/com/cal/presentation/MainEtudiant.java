package com.cal.presentation;

import com.cal.JDBCclass;
import com.cal.TcpServer;
import com.cal.persistence.RepositoryEtudiantJdbc;
import com.cal.persistence.RepositoryEtudiantMemoire;
import com.cal.service.ServiceEtudiant;

import java.sql.SQLException;

public class MainEtudiant {
    static void main() throws SQLException {
        // Configuration
        TcpServer.startTcpServer();
        JDBCclass.createDatabase();
        ServiceEtudiant service = new ServiceEtudiant(new RepositoryEtudiantMemoire());

        // Application logic
        service.createEtudiant(1, "Toto");
        IO.println(service.getEtudiant(1));
    }
}
