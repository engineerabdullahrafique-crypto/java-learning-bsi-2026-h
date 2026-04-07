package service;

import dal.CourseDaoImpl;
import dal.StudentDaoImpl;
import dao.CourseDao;
import dao.StudentDao;
import dto.CourseBasicDto;
import dto.StudentBasicDto;
import dto.StudentWithCoursesDto;
import entity.Course;
import entity.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentServiceImpl implements StudentService {
    private StudentDao studentDao = new StudentDaoImpl();
    private CourseDao courseDao = new CourseDaoImpl();

    @Override
    public void addStudent(StudentBasicDto studentBasicDto) {
        Student student = new Student();
        student.setName(studentBasicDto.getName());
        student.setAge(studentBasicDto.getAge());
        student.setGender(studentBasicDto.getGender());
        studentDao.insertStudent(student);
    }

    @Override
    public StudentWithCoursesDto viewStudentWithCourses(int id) {

        Student student = studentDao.findById(id);

        StudentWithCoursesDto studentWithCoursesDto = new StudentWithCoursesDto();
        studentWithCoursesDto.setId(student.getId());
        studentWithCoursesDto.setName(student.getName());

        List<CourseBasicDto> courseBasicDtoList = new ArrayList<>();
        for (Course c : student.getCourseList()) {
            CourseBasicDto courseBasicDto = new CourseBasicDto();
            courseBasicDto.setId(c.getId());
            courseBasicDto.setName(c.getName());
            courseBasicDtoList.add(courseBasicDto);
        }
        studentWithCoursesDto.setCourseDtoList(courseBasicDtoList);
        return studentWithCoursesDto;
    }

    @Override
    public void addStudentInCourse(int studentId, int courseId) {

        Student student = studentDao.findById(studentId);
        Course course = courseDao.findById(courseId);

        List<Course> studentCourseList = student.getCourseList();
        if (!studentCourseList.contains(course)) {
            studentCourseList.add(course);
        }
        student.setCourseList(studentCourseList);

        List<Student> courseStudents = course.getStudentList();
        if (!courseStudents.contains(student)) {
            courseStudents.add(student);
        }
        course.setStudentList(courseStudents);

//        studentDao.enrolledInCourse(studentId, courseId);

    }

    @Override
    public StudentBasicDto showStudentById(int id) {
        Student student = studentDao.findById(id);
        StudentBasicDto studentBasicDto = new StudentBasicDto();
        studentBasicDto.setId(student.getId());
        studentBasicDto.setName(student.getName());
        return studentBasicDto;
    }

    @Override
    public List<StudentBasicDto> showAllStudents() {
        List<Student> students = studentDao.findAll();
        List<StudentBasicDto> studentBasicDtos1 = new ArrayList<>();
        for(Student student: students){
            StudentBasicDto studentBasicDto = new StudentBasicDto();
            studentBasicDto.setId(student.getId());
            studentBasicDto.setName(student.getName());
            studentBasicDto.setAge(student.getAge());
            studentBasicDtos1.add(studentBasicDto);
        }
        return studentBasicDtos1;
    }
}
