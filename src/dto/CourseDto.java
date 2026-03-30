package dto;

public class CourseDto {
    private String courseName;

    public CourseDto(String courseName) {
        this.courseName = courseName;
    }

    public CourseDto(){}

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    @Override
    public String toString() {
        return "CourseDto{" +
                "courseName='" + courseName + '\'' +
                '}';
    }
}
