package com.javaExam;

public class Puppy extends Dog{

    public static void main(String[] args) {
        Puppy p1 = new Puppy();
        p1.age = 1;
        p1.name = "abc";

        p1.setColor("brown");
        System.out.println();

        System.out.println(p1.getColor());
    }
}
