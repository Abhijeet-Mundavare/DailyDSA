package com.javaExam;


class InvalidAgeForVotingException extends Exception{
    InvalidAgeForVotingException(String msg){
        super(msg);
    }
}

public class ExceptionHandling2 {

    public static void checkAge(int age) throws InvalidAgeForVotingException{
        if(age < 18){
            throw new InvalidAgeForVotingException("Age is not Eligible");
        }else{
            System.out.println("Eligible for voting");
        }
    }

    public static void main(String[] args) {

       try{
           checkAge(15);
       }catch (InvalidAgeForVotingException e){
           System.out.println(e.getMessage());
       }

        System.out.println("A");
        System.out.println("B");
    }
}
