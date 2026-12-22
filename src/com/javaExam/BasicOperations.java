package com.javaExam;

public class BasicOperations implements BasicOperation2{


    public static void add(int a, int b, int c){
        System.out.println(a+b+c);
    }

    public static void main(String[] args) {
        add(3,4,5);
        add(3,6,7);
//        add(5,6);


    }


    @Override
    public void add(String a, int b) {
        System.out.println(a+b);
    }
}
