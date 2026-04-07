package dal;

import dao.StudentDao;
import entity.Student;
import org.hibernate.Session;
import org.hibernate.Transaction;
import utils.HibernateDB;

import java.util.List;

public class StudentDaoImpl implements StudentDao {
    @Override
    public void insertStudent(Student student) {
        Session session = HibernateDB.getSession();
        Transaction transaction = session.beginTransaction();
        session.persist(student);
        transaction.commit();
        session.close();
    }

    @Override
    public Student findById(int id) {
        Session session = HibernateDB.getSession();
        Student student = session.find(Student.class, id);
        student.getCourseList().size();
        session.close();
        return student;
    }

    @Override
    public List<Student> findAll() {
        Session session = HibernateDB.getSession();
        List<Student> studentList = session.createQuery("From Student", Student.class).getResultList();
        session.close();
        return studentList;
    }
}
