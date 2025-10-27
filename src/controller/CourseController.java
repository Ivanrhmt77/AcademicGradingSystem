package controller;

import model.Course;
import service.CourseService;

public class CourseController {
    private CourseService courseService = new CourseService();

    public void displayAllCourses() {
        String format = "| %-6s | %-25s | %-6s |%n";

        System.out.format("\n+--------+---------------------------+--------+%n");
        System.out.format(format, "Code", "Nama Mata Kuliah", "SKS");
        System.out.format("+--------+---------------------------+--------+%n");
        for (Course course : courseService.getAllCourses()) {
            System.out.format(format,
                    course.getCode(),
                    course.getName(),
                    course.getCredit());
        }
        System.out.format("+--------+---------------------------+--------+%n");
    }
}
