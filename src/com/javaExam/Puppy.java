package com.javaExam;

public class Puppy extends Dog{

    public static void main(String[] args) {
        Puppy p1 = new Puppy();

        p1.setColor("white");
        System.out.println(p1.getColor());
    }
}
