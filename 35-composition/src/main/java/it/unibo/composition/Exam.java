package it.unibo.composition;

import java.util.Arrays;

public class Exam {
    private int id;
    private int maxStudents;
    private int registeredStudents;
    private String courseName;
    private Professor professor;
    private ExamRoom room;
    private Student[] students = {};

    public Exam(int id, int maxStudents, String courseName, Professor professor, ExamRoom room) {
        this.id = id;
        this.maxStudents = maxStudents;
        this.registeredStudents = 0;
        this.courseName = courseName;
        this.professor = professor;
        this.room = room;
    }

    public int getRegisteredStudents() {
        return registeredStudents;
    }

    public String getCourseName() {
        return courseName;
    }

    public Professor getProfessor() {
        return professor;
    }

    public ExamRoom getRoom() {
        return room;
    }
    
    public void registerStudent(Student student) {
        if (this.registeredStudents < this.maxStudents) {
            this.students[registeredStudents] = student;
        }
    }

    @Override
    public String toString() {
        return "Exam [id=" + id + ", maxStudents=" + maxStudents + ", registeredStudents=" + registeredStudents
                + ", courseName=" + courseName + ", professor=" + professor.getUsername() + ", room=" + room.getClass() + ", students="
                + Arrays.toString(students) + "]";
    }
    
}