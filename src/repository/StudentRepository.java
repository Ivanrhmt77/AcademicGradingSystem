package repository;

import java.util.ArrayList;
import java.util.List;

import model.Student;

public class StudentRepository {
    private List<Student> students = new ArrayList<>();

    public StudentRepository() {
        addDummyData();
    }

    private void addDummyData() {
        students.add(new Student("3123600004", "Muhammad Fajar Siddiq", "Teknik Informatika", 5));
        students.add(new Student("3123600005", "Ivan Rahmat Prakasa", "Teknik Informatika", 5));
        students.add(new Student("3123600007", "Rifki Alaudin", "Teknik Informatika", 5));
    }

    public List<Student> getStudents() {
        return students;
    }

    public Student getStudentById(String id) {
        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(id)) {
                return student;
            }
        }
        return null;
    }
}