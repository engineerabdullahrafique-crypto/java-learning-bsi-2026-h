package com.bsitask18.filehandling;

public class Main {

    public static void main(String[] args) {
        String pathLocation = "/Users/muabdullah/Desktop/FileHandling";
        FileFinder fileFinder=new FileFinder();
        fileFinder.listDirectoryWithSpecificExtension(pathLocation, "rtf");
    }
}
