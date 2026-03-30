package dal;

import dao.StudentDao;
import entity.Course;
import entity.Student;
import utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDaoImpl implements StudentDao {

    @Override
    public Student findById(int id) {
        String query = "SELECT * FROM student WHERE id=?";
        DatabaseConnection db = new DatabaseConnection();
        Connection con = db.getConnection();
        try {
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                int studentId = rs.getInt("id");
                String fname = rs.getString("fname");
                String lname = rs.getString("lname");
                int age = rs.getInt("age");

                return new Student(studentId, fname, lname, age);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public List<Course> findEnrollmentById(int id) {
        List<Course> courseList = new ArrayList<>();
        String query = "SELECT c.id, c.course_name " +
                "FROM course c " +
                "JOIN student_course sc ON c.id = sc.course_id " +
                "WHERE sc.student_id = ?";
        DatabaseConnection db = new DatabaseConnection();
        Connection con = db.getConnection();
        try {
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            System.out.println("Student With " + id + " Enrolled In");
            while (rs.next()) {
                int courseId = rs.getInt("id");
                String courseName = rs.getString("course_name");
                courseList.add(new Course(courseId, courseName));
                System.out.println("Course ID: " + courseId + ", Course Name: " + courseName);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return courseList;
    }
}
