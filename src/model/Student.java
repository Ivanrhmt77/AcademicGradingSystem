package model;

public class Student {
    private String id;
    private String name;
    private String major;
    private int semester;

    public Student(String id, String name, String major, int semester) {
        this.id = id;
        this.name = name;
        this.major = major;
        this.semester = semester;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getMajor() {
        return major;
    }

    public int getSemester() {
        return semester;
    }
}
