package model;

import java.util.List;

public class Major {
    private String majorName;
    private List<Student> students;

    public Major(String majorName, List<Student> students) {
        this.majorName = majorName;
        this.students = students;
    }

    public String getMajorName() {
        return majorName;
    }

    public List<Student> getStudents() {
        return students;
    }

    public int getTotalStudents() {
        return students.size();
    }
}