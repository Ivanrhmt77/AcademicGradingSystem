package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import model.Course;
import model.Student;
import model.StudentGrade;

public class GradeRepository {
    private List<StudentGrade> grades = new ArrayList<>();

    public GradeRepository() {
        initializeGrades();
        addDummyScores();
    }

    private void initializeGrades() {
        StudentRepository studentRepo = new StudentRepository();
        CourseRepository courseRepo = new CourseRepository();

        for (Student student : studentRepo.getStudents()) {
            for (Course course : courseRepo.getCourses()) {
                grades.add(new StudentGrade(student.getId(), course.getCode()));
            }
        }
    }

    private void addDummyScores() {
        findGrade("3123600004", "TI501").setAssignmentScore(85.0);
        findGrade("3123600004", "TI501").setMidExamScore(80.0);
        findGrade("3123600004", "TI501").setFinalExamScore(90.0);

        findGrade("3123600004", "TI502").setAssignmentScore(75.0);
        findGrade("3123600004", "TI502").setMidExamScore(85.0);
        findGrade("3123600004", "TI502").setFinalExamScore(80.0);

        findGrade("3123600005", "TI501").setAssignmentScore(90.0);
        findGrade("3123600005", "TI501").setMidExamScore(90.0);
        findGrade("3123600005", "TI501").setFinalExamScore(95.0);

        findGrade("3123600007", "TI503").setAssignmentScore(50.0);
        findGrade("3123600007", "TI503").setMidExamScore(60.0);
    }

    public StudentGrade findGrade(String studentId, String courseCode) {
        for (StudentGrade grade : grades) {
            if (grade.getStudentId().equalsIgnoreCase(studentId)
                    && grade.getCourseCode().equalsIgnoreCase(courseCode)) {
                return grade;
            }
        }
        return null;
    }

    public List<StudentGrade> getGradesByStudentId(String studentId) {
        return grades.stream()
                .filter(grade -> grade.getStudentId().equalsIgnoreCase(studentId))
                .collect(Collectors.toList());
    }
}
