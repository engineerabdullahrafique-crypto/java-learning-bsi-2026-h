package dto;

public class StudentDto {
    private String name;
    private String gender;

    public StudentDto(String name, String gender) {
        this.name = name;
        this.gender = gender;
    }

    public StudentDto(){}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "StudentDto{" +
                "name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                '}';
    }
}
