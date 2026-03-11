package com.bsitask15.customstudentsorting;

import java.util.Comparator;

public class StudentSorting implements Comparator<Student> {

    @Override
    public int compare(Student object1, Student object2) {
        int checkName = object1.getName().compareTo(object2.getName());
        if(checkName==0){
            checkName = Integer.compare(object1.getId(),object2.getId());
        }
        return checkName;
    }
}
