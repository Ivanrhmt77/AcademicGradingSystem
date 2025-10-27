package service;

import java.util.List;
import model.Course;
import model.StudentGrade;
import repository.CourseRepository;
import repository.GradeRepository;
import service.strategy.IGradingStrategy;
import service.strategy.StandardGradingStrategy;

public class GradingService {

    private GradeRepository gradeRepo = new GradeRepository();
    private CourseRepository courseRepo = new CourseRepository();
    private IGradingStrategy gradingStrategy;

    public GradingService() {
        this.gradingStrategy = new StandardGradingStrategy();
    }

    public void setGradingStrategy(IGradingStrategy gradingStrategy) {
        this.gradingStrategy = gradingStrategy;
    }

    public double calculateFinalScore(StudentGrade grade) {
        return gradingStrategy.calculateFinalScore(grade);
    }

    public String getGradeLetter(double finalScore) {
        return gradingStrategy.getGradeLetter(finalScore);
    }

    public double getGradePoint(double finalScore) {
        return gradingStrategy.getGradePoint(finalScore);
    }

    public double calculateGPA(String studentId) throws Exception {
        List<StudentGrade> studentGrades = gradeRepo.getGradesByStudentId(studentId);
        double totalPointsTimesCredits = 0.0;
        int totalCredits = 0;

        for (StudentGrade grade : studentGrades) {
            Course course = courseRepo.getCourseByCode(grade.getCourseCode());
            if (course == null) {
                throw new Exception("Inkonsistensi data: Matkul " + grade.getCourseCode() + " tidak ada.");
            }

            double finalScore = calculateFinalScore(grade);
            double gradePoint = getGradePoint(finalScore);
            int credits = course.getCredit();

            totalPointsTimesCredits += (gradePoint * credits);
            totalCredits += credits;
        }

        if (totalCredits == 0)
            return 0.0;
        return totalPointsTimesCredits / totalCredits;
    }

    public void updateGrades(String studentId, String courseCode, double assignment, double mid, double finalExam) {
        StudentGrade grade = gradeRepo.findGrade(studentId, courseCode);
        if (grade != null) {
            grade.setAssignmentScore(assignment);
            grade.setMidExamScore(mid);
            grade.setFinalExamScore(finalExam);
        }
    }

    public List<StudentGrade> getStudentGrades(String studentId) {
        return gradeRepo.getGradesByStudentId(studentId);
    }

    public StudentGrade findGrade(String studentId, String courseCode) {
        return gradeRepo.findGrade(studentId, courseCode);
    }
}
