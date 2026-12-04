package com.dsa.december;
import java.util.HashMap;
import java.util.HashSet;

public class Day3 {

    public static void finePair(int[] arr, int target) {
        HashSet<String> set = new HashSet<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<arr.length; i++){
            int need = target - arr[i];
            if(map.containsKey(need)){
                int a = Math.min(arr[i],need);
                int b = Math.max(arr[i],need);
                String pair = a+" : "+b;
                if(!set.contains(pair)){
                    set.add(pair);
                    System.out.println(pair);
                }
            }
            map.put(arr[i],i);
        }

    }

    public static void main(String[] args) {

    }

}