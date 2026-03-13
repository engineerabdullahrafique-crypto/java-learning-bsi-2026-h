package com.bsitask.customexception;

public class Main {

    public static void main(String[] args) {
        NullStringCheck nullStringCheck = new NullStringCheck();
        try {
            nullStringCheck.checkString(null);
        } catch (NullStringException e) {
            System.out.println(e);
        }
    }

}