package entity;

import java.util.List;

public class Teacher {
    private int id;
    private String name;
    private int age;
    private String gender;
    private List<Student> studentList;
    private List<Course> courseList;

    public Teacher(){}

    public Teacher(String name, int age, String gender, List<Student> studentList, List<Course> courseList) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.studentList = studentList;
        this.courseList = courseList;
    }

    public int getId() {
        return id;
    }

    /*public void setId(int id) {
        this.id = id;
    }*/

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public List<Student> getStudentList() {
        return studentList;
    }

    public void setStudentList(List<Student> studentList) {
        this.studentList = studentList;
    }

    public List<Course> getCourseList() {
        return courseList;
    }

    public void setCourseList(List<Course> courseList) {
        this.courseList = courseList;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                '}';
    }
}
