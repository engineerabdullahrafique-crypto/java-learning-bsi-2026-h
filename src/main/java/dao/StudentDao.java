package dao;

import entity.Student;

import java.util.List;

public interface StudentDao {

    void insertStudent(Student student);

    Student findById(int id);

    List<Student> findAll();

}
