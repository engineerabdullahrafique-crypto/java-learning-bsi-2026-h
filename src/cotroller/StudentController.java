package cotroller;

import dto.StudentDto;
import entity.Student;
import service.StudentService;
import service.StudentServiceImpl;

import java.util.List;
import java.util.Scanner;

public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    public void createStudent() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("---------------Enter Student Data---------------");
        System.out.println("Enter Student Name: ");
        String name = scanner.nextLine();
        System.out.println("Enter Student Gender: ");
        String gender = scanner.nextLine();
        StudentDto studentDto = new StudentDto();
        studentDto.setName(name);
        studentDto.setGender(gender);

        studentService.add(studentDto);
    }

    public void showAllStudent() {
        List<Student> studentList = studentService.getAllStudent();
        if (studentList == null || studentList.isEmpty()) {
            System.out.println("No Student Currently Addedd");
            return;
        }
        for (Student student : studentList) {
            System.out.println("-----------------------------");
            System.out.println("Student ID: " + student.getRollNumber());
            System.out.println("Student Name: " + student.getName());
            System.out.println("Gender: " + student.getGender());
        }
    }
}
