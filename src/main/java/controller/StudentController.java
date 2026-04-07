package controller;

import dto.StudentBasicDto;
import service.StudentService;
import service.StudentServiceImpl;

import java.util.Scanner;

public class StudentController {
    private StudentService studentService = new StudentServiceImpl();
    private Scanner scanner = new Scanner(System.in);

    public void add() {
        System.out.println("Enter Student Info: ");
        System.out.println("Enter Student Name: ");
        String name = scanner.nextLine();
        System.out.println("Enter Student Age: ");
        int age = scanner.nextInt();
        System.out.println("Enter Student Gender: ");
        String gender = scanner.nextLine();
        StudentBasicDto studentBasicDto = new StudentBasicDto();
        studentBasicDto.setName(name);
        studentBasicDto.setAge(age);
        studentBasicDto.setGender(gender);
        studentService.addStudent(studentBasicDto);
        System.out.println("Added Successfully: ");
    }

    public void addStudentInCourse() {
        System.out.println("Enter Student Id: ");
        int studentdId = scanner.nextInt();
        System.out.println("Enter Course Id: ");
        int courseId = scanner.nextInt();
        studentService.addStudentInCourse(studentdId, courseId);
    }

    public void viewStudentCourses() {
        System.out.println("Enter Student Id: ");
        int id = scanner.nextInt();
        studentService.viewStudentWithCourses(id);
    }

}
