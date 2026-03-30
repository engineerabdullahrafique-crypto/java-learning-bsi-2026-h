package controllers;

import entity.Student;
import service.StudentService;

import java.util.Scanner;

public class StudentController {
    private StudentService studentService;
    private Scanner scanner = new Scanner(System.in);

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    public void showCoursesOfStudentById() {
        System.out.println("Enter Student ID: ");
        int id = scanner.nextInt();
        studentService.getCoursesByStudentId(id);

    }
}
