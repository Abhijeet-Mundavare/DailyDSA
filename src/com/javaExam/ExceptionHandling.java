package com.javaExam;

public class ExceptionHandling{

    public static void main(String[] args) {

        int age = 17;

        try{
            if(age<18){
                throw new InvalidAgeException("Age not Valid");
            }
        }catch (InvalidAgeException e){
            System.out.println(e);
        }


    }
}
