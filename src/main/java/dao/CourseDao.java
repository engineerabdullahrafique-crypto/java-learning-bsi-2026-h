package dao;

import entity.Course;

import java.util.List;

public interface CourseDao {

    void insertCourse(Course course);

    Course findById(int id);

    List<Course> findAll();

}
