package service.strategy;

import model.StudentGrade;

public class StandardGradingStrategy implements IGradingStrategy {
    private static final double WEIGHT_ASSIGNMENT = 0.20;
    private static final double WEIGHT_MID_EXAM = 0.30;
    private static final double WEIGHT_FINAL_EXAM = 0.50;

    private static final double SCORE_A = 85;
    private static final double SCORE_A_MINUS = 80;
    private static final double SCORE_B_PLUS = 75;
    private static final double SCORE_B = 70;
    private static final double SCORE_B_MINUS = 65;
    private static final double SCORE_C_PLUS = 60;
    private static final double SCORE_C = 55;
    private static final double SCORE_D = 50;

    private static final double POINT_A = 4.0;
    private static final double POINT_A_MINUS = 3.7;
    private static final double POINT_B_PLUS = 3.3;
    private static final double POINT_B = 3.0;
    private static final double POINT_B_MINUS = 2.7;
    private static final double POINT_C_PLUS = 2.3;
    private static final double POINT_C = 2.0;
    private static final double POINT_D = 1.0;
    private static final double POINT_E = 0.0;

    @Override
    public double calculateFinalScore(StudentGrade grade) {
        double assignment = grade.getAssignment().getScore();
        double mid = grade.getMidExam().getScore();
        double finalExam = grade.getFinalExam().getScore();

        return (assignment * WEIGHT_ASSIGNMENT) + (mid * WEIGHT_MID_EXAM) + (finalExam * WEIGHT_FINAL_EXAM);
    }

    @Override
    public String getGradeLetter(double finalScore) {
        if (finalScore >= SCORE_A)
            return "A";
        if (finalScore >= SCORE_A_MINUS)
            return "A-";
        if (finalScore >= SCORE_B_PLUS)
            return "B+";
        if (finalScore >= SCORE_B)
            return "B";
        if (finalScore >= SCORE_B_MINUS)
            return "B-";
        if (finalScore >= SCORE_C_PLUS)
            return "C+";
        if (finalScore >= SCORE_C)
            return "C";
        if (finalScore >= SCORE_D)
            return "D";
        return "E";
    }

    @Override
    public double getGradePoint(double finalScore) {
        if (finalScore >= SCORE_A)
            return POINT_A;
        if (finalScore >= SCORE_A_MINUS)
            return POINT_A_MINUS;
        if (finalScore >= SCORE_B_PLUS)
            return POINT_B_PLUS;
        if (finalScore >= SCORE_B)
            return POINT_B;
        if (finalScore >= SCORE_B_MINUS)
            return POINT_B_MINUS;
        if (finalScore >= SCORE_C_PLUS)
            return POINT_C_PLUS;
        if (finalScore >= SCORE_C)
            return POINT_C;
        if (finalScore >= SCORE_D)
            return POINT_D;
        return POINT_E;
    }
}
