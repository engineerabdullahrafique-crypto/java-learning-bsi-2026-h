package com.bsitask18.filehandling;

import java.io.File;

public class FileFinder {

    public void listDirectoryWithSpecificExtension(String path, String extension) {
        File directoryPath = new File(path);
        if (!directoryPath.isDirectory() || !directoryPath.exists()) {
            System.out.println("Invalid Path");
            return;
        }
        File[] storeFiles = directoryPath.listFiles();
        boolean check = false;
        for (File item : storeFiles) {
            if (item.isFile() && item.getName().endsWith("." + extension)) {
                System.out.println(item.getName());
                check = true;
            }
        }
        if (!check) {
            System.out.println("No file found with extension: " + extension);
        }

    }
}
