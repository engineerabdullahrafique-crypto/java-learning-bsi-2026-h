package service;

import dto.CourseDto;
import dto.StudentDto;

import java.util.List;

public interface StudentService {
    StudentDto getStudentById(int id);
    List<CourseDto> getCoursesByStudentId(int id);
}
