package com.javaExam;

import java.io.*;

public class FileHandlingBuffer {

    public static void main(String[] args) {

        try {
            BufferedWriter bw1 = new BufferedWriter(new FileWriter("file1.txt"));
            BufferedWriter bw2 = new BufferedWriter(new FileWriter("file2.txt"));
            BufferedWriter bw3 = new BufferedWriter(new FileWriter ("file3.txt"));
            BufferedWriter bw4 = new BufferedWriter(new FileWriter("final.txt"));



            bw1.write("This is from file1");
            bw2.write("This is from file2");
            bw3.write("This is from file3");


            bw1.close();
            bw2.close();
            bw3.close();

            BufferedReader br1 = new BufferedReader(new FileReader("file1.txt"));
            BufferedReader br2 = new BufferedReader(new FileReader("file2.txt"));
            BufferedReader br3 = new BufferedReader(new FileReader ("file3.txt"));

            String line;
            while((line = br1.readLine()) != null){
                bw4.write(line);
                bw4.newLine();
            }

            while((line = br2.readLine()) != null){
                bw4.write(line);
                bw4.newLine();
            }

            while((line = br3.readLine()) != null){
                bw4.write(line);
                bw4.newLine();
            }


            bw4.close();

            br1.close();
            br2.close();
            br3.close();

            BufferedReader br4 = new BufferedReader(new FileReader("final.txt"));
            while((line = br4.readLine()) != null){
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}