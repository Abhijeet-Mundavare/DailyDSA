package com.examPrep;

public class Car {

    String name;
    int model;
    // constructor

    // default

    // user define constructor
    public Car(String name, int model) {
        System.out.println("First");
    this.name = name;
    this.model = model;
    }

    public Car(boolean a){
        System.out.println("Second Constructor ");
    }


public static void  addition(int a, int b){
    System.out.println("Two numbers sum : "+ (a+b));
}

    public static void  addition(int a, int b, int c){
        System.out.println("Three numbers sum : "+ (a+b+c));
    }

    // condtrctor overloading
    // same methodname but different parameters

    // oops
    // 1 imheritance 2 polymorphism 3 encapsulation 4 abstract
    // method overloading
    // method overriding

    // methods
    // identifiers isStatic return type methodName(){}
    // int string void boolean


    public static void main(String[] args) {
   // ClassName ObjectName = new Car();
    Car c1 = new Car(true);
    addition(5,7);
    addition(6,7,9);
    }
}
