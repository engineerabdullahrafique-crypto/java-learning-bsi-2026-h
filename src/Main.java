import controllers.StudentController;
import dal.StudentDaoImpl;
import dao.StudentDao;
import service.StudentService;
import service.StudentServiceImpl;

public class Main {
    public static void main(String[] args) {
        StudentDao studentDao = new StudentDaoImpl();
        StudentService studentService = new StudentServiceImpl(studentDao);
        StudentController studentController = new StudentController(studentService);
        studentController.showCoursesOfStudentById();
    }
}
