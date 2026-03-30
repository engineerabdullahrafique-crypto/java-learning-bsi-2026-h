package service;

import dao.StudentDao;
import dto.CourseDto;
import dto.StudentDto;
import entity.Course;
import entity.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentServiceImpl implements StudentService {
    private StudentDao studentDao;

    public StudentServiceImpl(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    @Override
    public StudentDto getStudentById(int id) {
        Student student = studentDao.findById(id);
        if (student == null) {
            System.out.println("Student not found");
            return null;
        }
        StudentDto studentDto = new StudentDto();
        System.out.println("ID: " + id);
        studentDto.setFname(student.getFname());
        studentDto.setLname(student.getLname());
        return studentDto;
    }

    @Override
    public List<CourseDto> getCoursesByStudentId(int id) {
        Student check = studentDao.findById(id);
        if (check == null) {
            System.out.println("Student not exist");
            return new ArrayList<>();
        }
        List<Course> courseList = studentDao.findEnrollmentById(id);
        if (courseList == null) {
            System.out.println("no course for this student");
            return new ArrayList<>();
        }
        List<CourseDto> courseDtoList = new ArrayList<>();
        for (Course course : courseList) {
            CourseDto courseDto = new CourseDto();
            courseDto.setCourseName(course.getCourseName());
            courseDtoList.add(courseDto);
        }
        return courseDtoList;
    }


}
