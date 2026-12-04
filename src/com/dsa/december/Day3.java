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

    public static int countPairs(int[] arr, int target){
        HashMap <Integer, Integer> map = new HashMap<>();
        int count = 0;
        for(int i=0; i<arr.length; i++){
            int need = target - arr[i];
            if(map.containsKey(need)){
                count += map.get(need);

            }
                map.put(arr[i], map.getOrDefault(arr[i],0)+1);
        }
        return count;
    }

    // Fixed Size Sliding Window

    public static int maxSumSubarray(int[] arr, int size){
        int sum = 0;
        for(int i=0; i<size; i++){
            sum += arr[i];
        }
        int max = sum;
        for(int i=size; i<arr.length; i++){
            sum -= arr[i-size];
            sum += arr[i];
            max = Math.max(sum , max);
        }
        return max;
    }

    public static void main(String[] args) {

    }

}