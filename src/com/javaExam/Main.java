package com.javaExam;

class InvalidAgeException extends Exception {

    InvalidAgeException(String message) {

        super(message);
    }
}

public class Main {
    public static void main(String[] args) throws InvalidAgeException{
        int age = 15;


            if (age < 18) {
                throw new InvalidAgeException("Age must be 18 or above");
            }

            System.out.println("Eligible to vote");
        }


}