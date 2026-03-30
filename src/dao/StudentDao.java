package dao;

import entity.Course;
import entity.Student;

import java.util.List;

public interface StudentDao {
    Student findById(int id);
    List<Course> findEnrollmentById(int id);
}
