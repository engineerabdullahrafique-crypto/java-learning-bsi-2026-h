package com.creationalpatterns.builderpattern;

public class Student {
    private String name;
    private int age;
    private String gender;
    private String email;

    private Student(StudentBuilder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.gender = builder.gender;
        this.email = builder.email;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
    public String getGender() {
        return gender;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    static class StudentBuilder {
        private String name;
        private int age;
        private String gender;
        private String email;

        public StudentBuilder(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public StudentBuilder withGender(String gender) {
            this.gender = gender;
            return this;
        }

        public StudentBuilder withEmail(String email) {
            this.email = email;
            return this;
        }

        public Student builder() {
            return new Student(this);
        }
    }
}
