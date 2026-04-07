package dal;

import dao.CourseDao;
import entity.Course;
import org.hibernate.Session;
import org.hibernate.Transaction;
import utils.HibernateDB;

import java.util.List;

public class CourseDaoImpl implements CourseDao {
    @Override
    public void insertCourse(Course course) {
        Session session = HibernateDB.getSession();
        Transaction transaction = session.beginTransaction();
        session.persist(course);
        transaction.commit();
        session.close();
    }

    @Override
    public Course findById(int id) {
        Session session = HibernateDB.getSession();
        Course course = session.find(Course.class, id);
        session.close();
        return course;
    }

    @Override
    public List<Course> findAll() {
        Session session = HibernateDB.getSession();
        List<Course> courseList = session.createQuery("From Course", Course.class).getResultList();
        session.close();
        return courseList;
    }
}
