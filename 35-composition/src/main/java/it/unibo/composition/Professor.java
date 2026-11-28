package it.unibo.composition;

import java.util.Arrays;

public class Professor implements User {

    private int id;
    private String name;
    private String surname;
    private String password;
    private String[] courses;

    public Professor(int id, String name, String surname, String password, String[] courses) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.password = password;
        this.courses = courses;
    }


    //Interpreted "getDescription" as a toString of sorts
    @Override
    public String getDescription() {
        return "Professor [id=" + id + ", name=" + name + ", surname=" + surname + ", password=" + password
                + ", courses=" + Arrays.toString(courses) + "]";
    }

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.name + this.surname;
    }

    public void replaceCourse (String newCourseName, int index) {
        this.courses[index] = newCourseName;
    }

    public void replaceAllCourses (String[] newCourses) {
        this.courses = newCourses;
    }
}
