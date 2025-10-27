package service;

import java.util.List;

import model.Course;
import repository.CourseRepository;

public class CourseService {
    private CourseRepository repo = new CourseRepository();

    public List<Course> getAllCourses() {
        return repo.getCourses();
    }

    public Course getCourseByCode(String code) throws Exception {
        Course course = repo.getCourseByCode(code);
        if (course != null) {
            return course;
        }
        throw new Exception("\nMata Kuliah dengan kode " + code + " tidak ditemukan!");
    }
}
