package edu.ia63.lab07;

import java.util.*;

import static java.util.Objects.requireNonNull;

public class Faculty {

    private final String name;
    private final Set<Student> students = new TreeSet<>();

    public Faculty(String name) {
        this.name = requireNonNull(name);
    }

    public String getName() {
        return name;
    }

    public void addStudent(Student student) {
        students.add(requireNonNull(student));
        student.setFaculty(this);
    }

    public Set<Student> getStudents() {
        return Collections.unmodifiableSet(students);
    }

    public int getStudentCount() {
        return students.size();
    }

}
