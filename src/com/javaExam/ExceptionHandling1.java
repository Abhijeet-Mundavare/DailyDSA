package com.javaExam;

class InValidMarksException extends Exception{
    InValidMarksException(String msg){
        super(msg);
    }
}

public class ExceptionHandling1 {

    public static void checkMarks(int marks) throws InValidMarksException{
        if(marks < 0 || marks >120){
            throw new InValidMarksException("Invalid Marks");
        }else{
            System.out.println("Valid Marks");
        }
    }

    public static void main(String[] args) {
        try{
            checkMarks(123);
        }catch (InValidMarksException e){
            System.out.println(e.getMessage());
        }
    }
}
