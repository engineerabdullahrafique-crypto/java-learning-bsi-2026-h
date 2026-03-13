package com.bsitask.customexception;

public class NullStringCheck {

    public void checkString(String stringToCheck) throws NullStringException {
        if (stringToCheck == null) {
            System.out.println("\nNull String Is Not Allowed");
            throw new NullStringException("Null String Exception Thrown");
        }
        System.out.println("String Is: " + stringToCheck);
    }

}
