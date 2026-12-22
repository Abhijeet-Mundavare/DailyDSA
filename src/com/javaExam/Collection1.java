package com.javaExam;
import java.util.*;

public class Collection1 {

    public static void main(String[] args) {

        // student name = [a,b,c,d]

        // crud - create retrive update delete
        ArrayList<String> arrList = new ArrayList<>();
        arrList.add("abc");
        arrList.add("xyz");
        arrList.get(0);
        arrList.set(0,"mnx");
        arrList.remove(1);


        System.out.println(arrList);

        HashMap<Integer,String> map = new HashMap<>();
        map.put(1,"abc");
    }
}
