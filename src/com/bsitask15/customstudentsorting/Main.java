package com.bsitask15.customstudentsorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> studentList = new ArrayList<>();
        studentList.add(new Student(1, "Bill", 22));
        studentList.add(new Student(2, "Robert", 24));
        studentList.add(new Student(3, "Bill", 21));
        studentList.add(new Student(4, "Robert", 74));
        studentList.add(new Student(4, "Aaron", 20));
        System.out.println("Before Sorting");
        for (Student student : studentList) {
            System.out.println(student);
        }

        System.out.println("\nAfter Sorting");
        studentList.sort(new StudentSorting());
//      Collections.sort(studentList ,new StudentSorting());
        for (Student student : studentList) {
            System.out.println(student);
        }

    }


}
