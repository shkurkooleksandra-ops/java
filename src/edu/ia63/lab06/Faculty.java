package edu.ia63.lab06;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static java.util.Objects.requireNonNull;

public class Faculty {

    private final String name;
    private final List<Student> students = new ArrayList<>();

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

    public List<Student> getStudents() {
        return Collections.unmodifiableList(students);
    }

    public int getStudentCount() {
        return students.size();
    }

}
