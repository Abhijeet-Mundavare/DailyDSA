package com.javaExam;

import java.io.*;

class StudentSer implements Serializable {
    int id;
    String name;

    StudentSer(int id, String name){
        this.id = id;
        this.name = name;
    }
}

public class Serilization1 {

   public  static void main(String[] args) {
        StudentSer s1 = new StudentSer(101,"Abhijeet");
        try{
            ObjectOutputStream out = new ObjectOutputStream( new FileOutputStream("studentser.txt"));
            out.writeObject(s1);

            ObjectInputStream in = new ObjectInputStream(new FileInputStream("studentser.txt"));
            Student s2 = (Student) in.readObject();
        }catch (Exception e){
            System.out.println(e);
        }
    }
}
