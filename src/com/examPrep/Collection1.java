package com.examPrep;

import java.util.*;

public class Collection1 {

    public static void main(String[] args) {
        // className <Datatypes> objectName = new Constructor
        ArrayList<Integer> arrList = new ArrayList<>();

        arrList.add(10);
        arrList.add(20);
        arrList.add(30);
        arrList.add(40);
        System.out.println(arrList);
        arrList.add(50);
        System.out.println(arrList);

        //
        LinkedList<Integer> ll = new LinkedList<>();
        ll.add(10);
                ll.add(20);
        ll.add(30);

        System.out.println(ll);

        // stack
        Stack<Integer> s1 = new Stack<>();
        s1.add(10);
        s1.add(20);
        s1.add(30);
        System.out.println(s1);
        s1.pop();
        System.out.println(s1);

        // sets
        HashSet<Integer> h1Set = new HashSet<>();
        h1Set.add(10);
        h1Set.add(20);
        h1Set.add(30);
        h1Set.add(40);
        h1Set.add(10);
        System.out.println(h1Set);

        // Map Key Value Stored in form of pairs
        // "Abc" : 21;
        HashMap<String,Integer> hm = new HashMap<>();
        hm.put("a",21);
        hm.put("b",22);
        hm.put("c",23);

        System.out.println(hm);
    }
}
