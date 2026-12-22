package com.javaExam;

 class Task1 extends Thread{

     @Override
     public void run() {
         for(int i=1; i<20; i++){
             System.out.println("Task1 : "+i);
         }
     }
 }

class Task2 extends  Thread{
    @Override
    public void run() {
        for(int i=1; i<20; i++){
            System.out.println("Task2 : "+i);
        }
    }
}

public class MyThread implements Runnable{

    @Override
    public void run() {
        System.out.println("Runnig thread");
    }

    public static void main(String[] args) {
       Task1 t1 = new Task1();
       Task2 t2 = new Task2();

       t1.start();
       t2.start();
    }


}
