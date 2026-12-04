package com.dsa.december;

import java.util.HashMap;
import java.util.Map;

public class Day2 {

    public static int[] twoSum(int[] arr, int target){
        if(arr.length == 0)
            return new int[]{-1,-1};

        int start = 0;
        int end = arr.length-1;

        while (start<end){
            int sum = arr[start] + arr[end];
            if(target > sum){
                start++;
            }else if(target < sum){
                end--;
            }else{
                return new int[]{start, end};
            }
        }
        return new int[] {-1,-1};
    }

    public static int[] twosum(int[] arr, int target){
        if(arr.length == 0){
            return new int[] {-1,-1};
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<arr.length; i++){
            map.put(arr[i],target-arr[i]);
        }
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(target-entry.getKey() == entry.getValue()){
                return new int[] {entry.getKey(), entry.getValue()};
            }
        }
        return new int[] {-1,-1};
    }

    // chatgpt approach for unsorted array
    public static int[] twoSumUnsorted(int[] arr, int target){
        if(arr.length == 0)
            return new int[] {-1,-1};

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<arr.length; i++){
            if(map.containsKey(target-arr[i])){
                return new int[] {i,map.get(target-arr[i])};
            }else{
                map.put(arr[i],i);
            }
        }
        return new int[]{-1,-1};
    }
}
