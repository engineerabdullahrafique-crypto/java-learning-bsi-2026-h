import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void createFile(String location) {
        File createFile = new File(location);
        if (createFile.exists()) {
            System.out.println("File Is Already Created At " + location);
            return;
        } else {
            try {
                createFile.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void writeInFile(String location, String content) {
        File chekFile = new File(location);
        if (!chekFile.exists()) {
            System.out.println("File Not Found Create File First");
        }
        try {
            FileWriter writer1 = new FileWriter(location);
            writer1.write(content);
            writer1.close();
        } catch (IOException e) {
            System.out.println("Error occur while try to write");
            throw new RuntimeException(e);
        }
    }

    public static void readFile(String location) {
        File checkFile = new File(location);
        if (!checkFile.exists()) {
            System.out.println("First Create File Thenn Try Again To Read From");
            return;
        }
        try {
            Scanner scanner1 = new Scanner(checkFile);
            while(scanner1.hasNextLine()){
                System.out.println(scanner1.nextLine());
            }
            scanner1.close();
        } catch (FileNotFoundException e) {
            System.out.println("Unable to read");
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        String location = "/Users/muabdullah/Desktop/FileHandling/students.txt";
        System.out.println("Enter data to write into the file: ");
        Scanner dataFromComsole = new Scanner(System.in);
        String content = dataFromComsole.nextLine();
        createFile(location);
        writeInFile(location,content);
        readFile(location);


    }
}
