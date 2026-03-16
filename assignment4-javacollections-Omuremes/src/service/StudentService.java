package service;

import model.Student;
import java.util.ArrayList;
import java.util.Iterator;

public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();

    public void initializeStudents() {
        if (!students.isEmpty()) {
            return;
        }
        students.add(new Student(1, "Aruzhan", 3.8));
        students.add(new Student(2, "Nursultan", 1.9));
        students.add(new Student(3, "Amina", 3.2));
        students.add(new Student(4, "Dias", 2.7));
        students.add(new Student(5, "Madina", 1.7));
    }

    public void removeLowGPA() {
        students.removeIf(student -> student.getGpa() < 2.0);
    }

    public void findHighestGPA() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }
        Student topStudent = students.get(0);
        for (Student student : students) {
            if (student.getGpa() > topStudent.getGpa()) {
                topStudent = student;
            }
        }
        System.out.println("Highest GPA student: " + topStudent);
    }

    public void insertAtIndex() {
        Student newStudent = new Student(6, "Ermek", 3.4);
        if (students.size() >= 2) {
            students.add(2, newStudent);
        } else {
            students.add(newStudent);
        }
    }

    public void printStudents() {
        if (students.isEmpty()) {
            System.out.println("No students to display.");
            return;
        }
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
