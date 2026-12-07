package edu.ia63.lab08;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Task26 {

    public static void main(String[] args) {

        Faculty informatics = new Faculty("Факультет інформатики");
        Faculty mathematics = new Faculty("Математичний факультет");

        informatics.addStudent(
                new Student("Олександр", "Коваленко", "ІА-001", 95.5)
        );
        informatics.addStudent(
                new Student("Марія", "Шевченко", "ІА-002", 89.0)
        );

        mathematics.addStudent(
                new Student("Андрій", "Бондар", "МТ-001", 91.5)
        );
        mathematics.addStudent(
                new Student("Олена", "Мельник", "МТ-002", 87.0)
        );

        Set<Faculty> faculties = new HashSet<>();
        faculties.add(informatics);
        faculties.add(mathematics);

        Institution institution = new Institution(
                "Національний університет",
                faculties
        );

        System.out.println(institution.getName());

        int totalStudents = 0;
        Iterator<Faculty> facultyIterator = institution.getFaculties().iterator();

        while (facultyIterator.hasNext()) {
            Faculty faculty = facultyIterator.next();
            totalStudents += faculty.getStudentCount();
        }

        System.out.println("Усього студентів: " + totalStudents);

        Faculty maxStudentFaculty = null;
        int maxStudentCount = -1;

        for (Faculty faculty : institution.getFaculties()) {
            int count = faculty.getStudentCount();

            if (count > maxStudentCount) {
                maxStudentFaculty = faculty;
                maxStudentCount = count;
            }
        }

        if (maxStudentFaculty != null) {
            System.out.println(
                    "Факультет із найбільшою кількістю студентів: "
                            + maxStudentFaculty.getName()
                            + " (" + maxStudentCount + ")"
            );
        }

        Set<Student> coolStudents = new HashSet<>();
        Iterator<Faculty> facultiesIter = institution.getFaculties().iterator();

        while (facultiesIter.hasNext()) {
            Faculty currentFaculty = facultiesIter.next();
            Iterator<Student> studentIter = currentFaculty.getStudents().iterator();

            while (studentIter.hasNext()) {
                Student student = studentIter.next();
                double grade = student.getAverageGrade();

                if (grade >= 95 && grade <= 100) {
                    coolStudents.add(student);
                }
            }
        }

        System.out.println("Студенти із середнім балом від 95 до 100:");

        for (Student student : coolStudents) {
            System.out.println(
                    student.getName() + " "
                            + student.getLastName() + ": "
                            + student.getAverageGrade()
            );
        }

        String recordBookNumber = "ІА-002";
        Student foundStudent = informatics.findStudentByRecordBookNumber(recordBookNumber);

        System.out.println("Пошук за номером залікової книжки: " + recordBookNumber);

        if (foundStudent != null) {
            System.out.println(
                    foundStudent.getName() + " " + foundStudent.getLastName()
                            + ", факультет: " + foundStudent.getFaculty().getName()
                            + ", середній бал: " + foundStudent.getAverageGrade()
            );
        } else {
            System.out.println("Студента не знайдено");
        }
    }
}
