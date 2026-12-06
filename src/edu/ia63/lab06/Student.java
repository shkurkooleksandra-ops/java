package edu.ia63.lab06;

import static java.util.Objects.requireNonNull;

public class Student {

    private final String name;
    private final String lastName;
    private final String recordBookNumber;
    private Double averageGrade;
    private Faculty faculty;

    public Student(String name, String lastName, String recordBookNumber, Double averageGrade) {
        this.name = requireNonNull(name);
        this.lastName = requireNonNull(lastName);
        this.recordBookNumber = requireNonNull(recordBookNumber);
        setAverageGrade(averageGrade);
    }

    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    public String getRecordBookNumber() {
        return recordBookNumber;
    }

    public Double getAverageGrade() {
        return averageGrade;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    public void setAverageGrade(Double averageGrade) {
        if (averageGrade == null
                || !Double.isFinite(averageGrade)
                || averageGrade < 0
                || averageGrade > 100) {
            throw new IllegalArgumentException(
                    "Invalid average grade value: " + averageGrade
            );
        }
        this.averageGrade = averageGrade;
    }
}
