package service;

import dto.StudentDto;
import entity.Student;

import java.util.List;

public interface StudentService {

    void add(StudentDto studentdto);

    List<Student> getAllStudent();
}
