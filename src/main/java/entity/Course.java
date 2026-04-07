package entity;

import java.util.List;

public class Course {
    private int id;
    private String name;
    private List<Student> studentList;
    private List<Teacher> teacherList;

    public Course() {
    }

    public Course(String name, List<Student> studentList, List<Teacher> teacherList) {
        this.name = name;
        this.studentList = studentList;
        this.teacherList = teacherList;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Student> getStudentList() {
        return studentList;
    }

    public void setStudentList(List<Student> studentList) {
        this.studentList = studentList;
    }

    public List<Teacher> getTeacherList() {
        return teacherList;
    }

    public void setTeacherList(List<Teacher> teacherList) {
        this.teacherList = teacherList;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
