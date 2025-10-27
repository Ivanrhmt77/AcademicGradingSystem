package controller;

import java.util.List;
import java.util.Scanner;

import model.Course;
import model.Student;
import model.StudentGrade;
import service.CourseService;
import service.GradingService;
import service.StudentService;

public class GradingController {
    private Scanner input = new Scanner(System.in);
    private StudentService studentService = new StudentService();
    private CourseService courseService = new CourseService();
    private GradingService gradingService = new GradingService();

    public void inputGrade() {
        try {
            System.out.print("\nMasukkan NRP Mahasiswa: ");
            String studentId = input.nextLine();
            Student student = studentService.getStudentById(studentId);
            System.out.println("Mahasiswa ditemukan: " + student.getName());

            System.out.print("\nMasukkan Kode Mata Kuliah: ");
            String courseCode = input.nextLine();
            Course course = courseService.getCourseByCode(courseCode);
            System.out.println("Mata Kuliah ditemukan: " + course.getName());

            StudentGrade grade = gradingService.findGrade(studentId, courseCode);
            double oldAssignment = grade.getAssignment().getScore();
            double oldMid = grade.getMidExam().getScore();
            double oldFinal = grade.getFinalExam().getScore();

            double assignment = readDouble("Masukkan Nilai Tugas (" + oldAssignment + "): ", oldAssignment);
            double midExam = readDouble("Masukkan Nilai UTS (" + oldMid + "): ", oldMid);
            double finalExam = readDouble("Masukkan Nilai UAS (" + oldFinal + "): ", oldFinal);

            gradingService.updateGrades(studentId, courseCode, assignment, midExam, finalExam);
            System.out.println("\nNilai berhasil diupdate.");

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void displayStudentGPA() {
        try {
            System.out.print("\nMasukkan NRP Mahasiswa: ");
            String studentId = input.nextLine();
            Student student = studentService.getStudentById(studentId);

            System.out.println("\n===== Transkrip Akademik =====");
            System.out.println("NRP\t : " + student.getId());
            System.out.println("Nama\t : " + student.getName());
            System.out
                    .println("---------------------------------------------------------------------------------------");
            System.out.format("| %-6s | %-25s | %-3s | %-6s | %-6s | %-6s | %-6s | %-5s |%n",
                    "Kode", "Mata Kuliah", "SKS", "Tugas", "UTS", "UAS", "Akhir", "Nilai");
            System.out
                    .println("---------------------------------------------------------------------------------------");

            List<StudentGrade> grades = gradingService.getStudentGrades(studentId);

            for (StudentGrade grade : grades) {
                Course course = courseService.getCourseByCode(grade.getCourseCode());

                double finalScore = gradingService.calculateFinalScore(grade);
                String gradeLetter = gradingService.getGradeLetter(finalScore);

                System.out.format("| %-6s | %-25s | %-3d | %-6.2f | %-6.2f | %-6.2f | %-6.2f | %-5s |%n",
                        course.getCode(), course.getName(), course.getCredit(),
                        grade.getAssignment().getScore(), grade.getMidExam().getScore(),
                        grade.getFinalExam().getScore(),
                        finalScore, gradeLetter);
            }
            System.out
                    .println("---------------------------------------------------------------------------------------");

            double gpa = gradingService.calculateGPA(studentId);
            System.out.format("\nIPK (GPA): %.2f%n", gpa);

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    private double readDouble(String prompt, double defaultValue) {
        while (true) {
            try {
                System.out.print(prompt);
                String line = input.nextLine();
                if (line.isEmpty()) {
                    return defaultValue;
                }
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.err.println("Input tidak valid, masukkan angka.");
            }
        }
    }
}
