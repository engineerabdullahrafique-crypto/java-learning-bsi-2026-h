package service;

import dto.StudentBasicDto;
import dto.StudentWithCoursesDto;

import java.util.List;

public interface StudentService {

    void addStudent(StudentBasicDto studentBasicDto);

    StudentWithCoursesDto viewStudentWithCourses(int id);

    void addStudentInCourse(int studentId, int courseId);

    StudentBasicDto showStudentById(int id);

    List<StudentBasicDto> showAllStudents();

}
