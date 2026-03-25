package com.creationalpatterns.builderpattern;

public class Main {
    public static void main(String[] args){
        Student std1 = new Student.StudentBuilder("ab",22)
                .withEmail("ab@gmail.com")
                .builder();
        System.out.println(std1);
    }
}
