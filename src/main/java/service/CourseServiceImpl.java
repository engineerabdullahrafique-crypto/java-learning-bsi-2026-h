package service;

import dal.CourseDaoImpl;
import dao.CourseDao;
import dto.CourseBasicDto;
import entity.Course;

import java.util.ArrayList;
import java.util.List;

public class CourseServiceImpl implements CourseService {
    private CourseDao courseDao = new CourseDaoImpl();

    @Override
    public void addCourse(CourseBasicDto courseBasicDto) {
        Course course = new Course();
        course.setName(courseBasicDto.getName());
        courseDao.insertCourse(course);
    }

    @Override
    public CourseBasicDto showCourseById(int id) {
        Course course = courseDao.findById(id);
        CourseBasicDto courseBasicDto = new CourseBasicDto();
        courseBasicDto.setId(course.getId());
        courseBasicDto.setName(course.getName());
        return courseBasicDto;
    }

    @Override
    public List<CourseBasicDto> showAllCourses() {
        List<Course> courseList = courseDao.findAll();
        List<CourseBasicDto> courseBasicDtoList = new ArrayList<>();
        for (Course c : courseList) {
            CourseBasicDto courseBasicDto = new CourseBasicDto();
            courseBasicDto.setId(c.getId());
            courseBasicDto.setName(c.getName());
        }
        return courseBasicDtoList;
    }
}
