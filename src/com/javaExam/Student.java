package com.javaExam;

//Question 1: Class and Object
//Write a Java program to create a class Student with the following:
//        1. Two data members: name and rollNo.
//2. Create a method display() to display student details.
//        3. Create an object of the Student class in the main() method.
//4. Assign values and display the details.


 class Student {
    // fields
    String name;
    int rollNo;

    // constructor
    Student(String name, int rollNo){
        this.name = name;
        this.rollNo = rollNo;
    }

    // method
    public void display(){
        System.out.println(rollNo);
        System.out.println(name);
    }


    public void add(int a, int b){
        System.out.println(a+b);
    }

   public static void main(String[] args) {
    // ClassName objectName = new ClassName();
        Student s1 = new Student("abc",21);
       Student s2 = new Student("xyz",26);
       Student s3 = new Student("cod",23);
       Student s4 = new Student("mob",24);
       Student s5 = new Student("ijk",25);

       Student[] arr = new Student[]{s1,s2,s3,s4,s5};

       int a = s1.rollNo;

      for(Student s:arr){
          if(s.rollNo > a){
              a = s.rollNo;
          }
      }

       System.out.println(a);
    }
}
