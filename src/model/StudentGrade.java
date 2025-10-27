package model;

import model.assessment.Assessment;
import model.assessment.Assignment;
import model.assessment.FinalExam;
import model.assessment.MidExam;

public class StudentGrade {
    private String studentId;
    private String courseCode;

    private Assessment assignment;
    private Assessment midExam;
    private Assessment finalExam;

    public StudentGrade(String studentId, String courseCode) {
        this.studentId = studentId;
        this.courseCode = courseCode;

        this.assignment = new Assignment(courseCode);
        this.midExam = new MidExam(courseCode);
        this.finalExam = new FinalExam(courseCode);
    }

    public String getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public Assessment getAssignment() {
        return assignment;
    }

    public Assessment getMidExam() {
        return midExam;
    }

    public Assessment getFinalExam() {
        return finalExam;
    }

    public boolean setAssignmentScore(double score) {
        try {
            this.assignment.setScore(score);
            return true;
        } catch (IllegalArgumentException e) {
            System.err.println("Error Nilai Tugas: " + e.getMessage());
            return false;
        }
    }

    public boolean setMidExamScore(double score) {
        try {
            this.midExam.setScore(score);
            return true;
        } catch (IllegalArgumentException e) {
            System.err.println("Error Nilai UTS: " + e.getMessage());
            return false;
        }
    }

    public boolean setFinalExamScore(double score) {
        try {
            this.finalExam.setScore(score);
            return true;
        } catch (IllegalArgumentException e) {
            System.err.println("Error Nilai UAS: " + e.getMessage());
            return false;
        }
    }
}
