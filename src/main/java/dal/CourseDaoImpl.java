package dal;

import dao.CourseDao;
import entity.Course;

import java.util.List;

public class CourseDaoImpl  implements CourseDao {
    @Override
    public void insertCourse(Course course) {

    }

    @Override
    public Course findById(int id) {
        return null;
    }

    @Override
    public List<Course> findAll() {
        return List.of();
    }
}
