package dao;

import dto.StudentDto;
import entity.Student;

import java.util.List;

public interface StudentDao {
    void save(Student student);
    List<Student> getAllStudent();
}
