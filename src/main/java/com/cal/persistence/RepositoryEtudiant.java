package com.cal.persistence;

import com.cal.modele.Etudiant;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class RepositoryEtudiant {
    // JDBC driver name and database URL
    static final String JDBC_DRIVER = "org.h2.Driver";
    static final String DB_URL = "jdbc:h2:mem:exercicejdbc;DB_CLOSE_DELAY=-1";

    //  Database credentials
    static final String USER = "sa";
    static final String PASS = "";

    static Connection conn = null;
    static Statement stmt = null;

    static {
        // STEP 1: Register JDBC driver
        try {
            Class.forName(JDBC_DRIVER);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

    }


    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, USER, PASS);
    }

    public static void createDatabase() throws SQLException {
        conn = getConnection();
        stmt = conn.createStatement();
        String sql =  "CREATE TABLE   ETUDIANT  " +
                "(id INTEGER not NULL, " +
                " studentname VARCHAR(255), " +
                " PRIMARY KEY ( id ))";
        stmt.executeUpdate(sql);
        stmt.close();
        conn.close();
    }

    public RepositoryEtudiant() {
        try {
            createDatabase();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void save(Etudiant etudiant) {
        // Open a connection
        try(Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
            Statement stmt = conn.createStatement();
        ) {
            // Execute a query
            String sql = "INSERT INTO Etudiant VALUES ("+ etudiant.getId() +",'" + etudiant.getStudentName() + "');";
            stmt.executeUpdate(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }

        }
    }
}
