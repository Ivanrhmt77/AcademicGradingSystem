package controller;

import java.util.Scanner;

import model.Student;
import service.StudentService;

public class StudentController {
    private StudentService studentService = new StudentService();
    private Scanner input = new Scanner(System.in);

    public void displayAllStudents() {
        String format = "| %-10s | %-25s | %-20s | %-10s |%n";

        System.out.format("\n+------------+---------------------------+----------------------+------------+%n");
        System.out.format(format, "ID", "Nama", "Jurusan", "Semester");
        System.out.format("+------------+---------------------------+----------------------+------------+%n");
        for (Student student : studentService.getAllStudents()) {
            System.out.format(format,
                    student.getId(),
                    student.getName(),
                    student.getMajor(),
                    student.getSemester());
        }
        System.out.format("+------------+---------------------------+----------------------+------------+%n");
    }

    public void displayStudentById() {
        System.out.print("\nMasukkan NRP Mahasiswa: ");
        String id = input.nextLine();
        try {
            Student student = studentService.getStudentById(id);
            System.out.println("\n===== Informasi Mahasiswa =====");
            System.out.println("Nama\t : " + student.getName());
            System.out.println("NRP\t : " + student.getId());
            System.out.println("Jurusan\t : " + student.getMajor());
            System.out.println("Semester : " + student.getSemester());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
