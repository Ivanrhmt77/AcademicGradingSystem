package repository;

import java.util.ArrayList;
import java.util.List;

import model.Course;

public class CourseRepository {
    private List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        addDummyData();
    }

    private void addDummyData() {
        courses.add(new Course("TI501", "Algoritma", 3));
        courses.add(new Course("TI502", "Struktur Data", 3));
        courses.add(new Course("TI503", "Basis Data", 3));
    }

    public List<Course> getCourses() {
        return courses;
    }

    public Course getCourseByCode(String code) {
        for (Course course : courses) {
            if (course.getCode().equalsIgnoreCase(code)) {
                return course;
            }
        }
        return null;
    }
}