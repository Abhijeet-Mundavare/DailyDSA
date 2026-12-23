package com.javaExam;

class MyTask1 implements Runnable{


   synchronized public void run() {
        for(int i=1; i<5; i++){
            System.out.println("Thread 1: "+i);

        }
        System.out.println("Completed");
    }
}

class MyTask2 extends Thread{
    @Override
    public void run() {
        for(int i=1; i<20; i++){
            System.out.println("Thread 2 : "+i);
        }

        System.out.println("Completed");
    }
}



public class MyThread2 extends Thread{

    @Override
    public void run() {
       for(int i=1; i<10; i++){
           System.out.println(i);
       }
    }

    public static void main(String[] args) {
        MyTask1 t1 = new MyTask1();

        Thread t2 = new Thread(t1);
        Thread t3 = new Thread(t1);

        try{
            t2.start();
            t3.start();
        }catch (Exception e){
            System.out.println(e);
        }
    }
}
