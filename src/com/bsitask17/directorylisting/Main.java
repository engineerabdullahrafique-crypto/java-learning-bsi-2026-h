package com.bsitask17.directorylisting;

import java.io.File;

public class Main {

    public static void listDirectory(String path) {
        File directoryPath = new File(path);
        if (!directoryPath.isDirectory() || !directoryPath.exists()) {
            System.out.println("Invalid directory");
            return;
        }
        File[] storeList = directoryPath.listFiles();
        for (File listItem : storeList) {
            if (listItem.isDirectory()) {
                System.out.println("Directory: " + listItem.getName());
            } else if (listItem.isFile()) {
                System.out.println("File: " + listItem.getName());
            }
        }
    }

    public static void main(String[] args) {
        String path = "/Users/muabdullah/Desktop/FileHandling";
        listDirectory(path);
    }
}
