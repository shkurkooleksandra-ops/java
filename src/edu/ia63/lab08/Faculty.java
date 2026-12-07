package edu.ia63.lab08;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static java.util.Objects.requireNonNull;

public class Faculty {

    private final String name;
    private final Set<Student> students = new HashSet<>();
    private final Map<String, Student> studentsByRecordBookNumber = new HashMap<>();

    public Faculty(String name) {
        this.name = requireNonNull(name);
    }

    public String getName() {
        return name;
    }

    public void addStudent(Student student) {
        requireNonNull(student);
        if (student.getFaculty() != null && student.getFaculty() != this) {
            throw new IllegalArgumentException("Student already belongs to another faculty");
        }
        if (students.add(student)) {
            studentsByRecordBookNumber.put(student.getRecordBookNumber(), student);
            student.setFaculty(this);
        }
    }

    public Set<Student> getStudents() {
        return Collections.unmodifiableSet(students);
    }

    public int getStudentCount() {
        return students.size();
    }

    public Student findStudentByRecordBookNumber(String recordBookNumber) {
        return studentsByRecordBookNumber.get(requireNonNull(recordBookNumber));
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Faculty)) {
            return false;
        }
        Faculty other = (Faculty) object;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
