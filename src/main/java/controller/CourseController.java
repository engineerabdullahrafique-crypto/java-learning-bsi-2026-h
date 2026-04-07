package controller;

import dto.CourseBasicDto;
import service.CourseService;
import service.CourseServiceImpl;

import java.util.Scanner;

public class CourseController {
    private CourseService courseService = new CourseServiceImpl();
    private Scanner scanner = new Scanner(System.in);

    public void createCourse() {
        System.out.println("Enter Course Name: ");
        String courseName = scanner.nextLine();
        CourseBasicDto courseBasicDto = new CourseBasicDto();
        courseBasicDto.setName(courseName);
        courseService.addCourse(courseBasicDto);
        System.out.println("Course Create Successfully: ");
    }
}
