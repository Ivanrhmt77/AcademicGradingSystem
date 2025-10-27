package service.strategy;

import model.StudentGrade;

public interface IGradingStrategy {
    double calculateFinalScore(StudentGrade grade);

    String getGradeLetter(double finalScore);

    double getGradePoint(double finalScore);
}