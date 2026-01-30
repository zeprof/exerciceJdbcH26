package com.cal.modele;

public class Etudiant {
    private final long id;
    private final String studentName;

    public Etudiant(long id, String studentName) {
        this.id = id;
        this.studentName = studentName;
    }

    public long getId() {
        return id;
    }

    public String getStudentName() {
        return studentName;
    }
}
