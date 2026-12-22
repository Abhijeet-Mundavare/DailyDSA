package com.javaExam;

public class Dog extends Animal{

    private String color;

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.age = 3;
        d1.name = "abc";



        d1.run();

    }
}
