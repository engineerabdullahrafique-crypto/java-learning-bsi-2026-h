package service;

import dal.StudentDaoImpl;
import dao.StudentDao;
import dto.StudentDto;
import entity.Student;

import java.util.List;

public class StudentServiceImpl implements StudentService {
    private StudentDao studentDao;

    public StudentServiceImpl(StudentDao studentDao) {
        this.studentDao = new StudentDaoImpl();
    }

    @Override
    public void add(StudentDto studentDto) {
        Student student = new Student();
        student.setName(studentDto.getName());
        student.setGender(studentDto.getGender());
        studentDao.save(student);
    }

    @Override
    public List<Student> getAllStudent() {
        return studentDao.getAllStudent();
    }
}
