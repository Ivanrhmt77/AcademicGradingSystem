package service;

import java.util.List;

import model.Student;
import repository.StudentRepository;

public class StudentService {
    private StudentRepository repo = new StudentRepository();

    public List<Student> getAllStudents() {
        return repo.getStudents();
    }

    public Student getStudentById(String id) throws Exception {
        Student student = repo.getStudentById(id);
        if (student != null) {
            return student;
        }
        throw new Exception("\nMahasiswa dengan ID " + id + " tidak ditemukan!");
    }
}
