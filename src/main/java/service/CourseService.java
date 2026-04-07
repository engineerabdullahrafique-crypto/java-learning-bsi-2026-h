package service;

import dto.CourseBasicDto;

import java.util.List;

public interface CourseService {

    void addCourse(CourseBasicDto courseBasicDto);

    CourseBasicDto showCourseById(int id);

    List<CourseBasicDto> showAllCourses();

}
