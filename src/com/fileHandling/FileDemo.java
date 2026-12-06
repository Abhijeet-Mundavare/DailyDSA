package com.fileHandling;

import java.io.*;
import java.util.Scanner;

public class FileDemo {

    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);

        // Create a file
        File f = new File("Student.txt");

        if (f.createNewFile()) {
            System.out.println("File Created Successfully");
        } else {
            System.out.println("File Already Exists");
        }

        // Accept data from user
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter College Name: ");
        String college = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        // Write data into file
        FileWriter fw = new FileWriter(f);

        fw.write("Student Name: " + name + "\n");
        fw.write("College Name: " + college + "\n");
        fw.write("Course: " + course + "\n");

        fw.close();

        System.out.println("Data Written Successfully!");
        System.out.println("File Location: " + f.getAbsolutePath());

        sc.close();
    }
}

