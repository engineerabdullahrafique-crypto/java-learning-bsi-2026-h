package dto;

import java.util.List;

public class StudentWithCoursesDto {
    private int id;
    private String name;
    private List<CourseBasicDto> courseDtoList;

    public StudentWithCoursesDto() {
    }

    public StudentWithCoursesDto(String name, List<CourseBasicDto> courseDtoList) {
        this.name = name;
        this.courseDtoList = courseDtoList;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<CourseBasicDto> getCourseDtoList() {
        return courseDtoList;
    }

    public void setCourseDtoList(List<CourseBasicDto> courseDtoList) {
        this.courseDtoList = courseDtoList;
    }
}
