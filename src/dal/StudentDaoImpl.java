package dal;

import dao.StudentDao;
import entity.Student;
import utils.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDaoImpl implements StudentDao {
    @Override
    public void save(Student student) {
        String query = "Insert into student(name,gender) Values(?,?);";
        DatabaseConnection db = new DatabaseConnection();
        Connection con = db.getConnectiob();
        try {
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, student.getName());
            pst.setString(2, student.getGender());
            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Added Successfully");
            } else {
                System.out.println("Student Insertion failed");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Student> getAllStudent() {
        List<Student> studentList = new ArrayList<>();
        String query = "Select * from student;";
        DatabaseConnection db = new DatabaseConnection();
        Connection con = db.getConnectiob();
        Statement stmt = null;
        try {
            stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String gender = rs.getString("gender");
                Student student = new Student(id, name, gender);
                studentList.add(student);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return studentList;
    }
}
