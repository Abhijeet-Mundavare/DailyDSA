package com.dsa.december;

import java.util.HashMap;
import java.util.Map;

public class Day1 {

    public static int largeElement(int[] arr){
        int max = Integer.MIN_VALUE;
        for(int i=0; i< arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        if(max == Integer.MIN_VALUE)
            return -1;

        return max;
    }

    public static int secondLarge(int[] arr){
        if(arr.length == 0)
            return -1;
        int max = Integer.MIN_VALUE;
        int secLarge = Integer.MIN_VALUE;

        for(int i=0; i<arr.length; i++){
            if(arr[i]>max){
                secLarge = max;
                max = arr[i];
            }else if(arr[i]>secLarge && arr[i]<max)
                secLarge = arr[i];
        }

        if(secLarge == Integer.MIN_VALUE)
            return -1;

        return secLarge;
    }

    // this is my approach for checking weather is array is sorted or not
    public static boolean isSorted(int[] arr){
        int first = 0;
        int second = 1;
        boolean flag = true;
        while (second < arr.length){
            if(arr[first] == arr[second])
                second++;
            else if (arr[first] < arr[second]){
                first = second;
                second++;
            }else if (arr[first] > arr[second]){
                flag = false;
                break;
            }
        }
        return flag;
    }

    // chatgpt approach
    public static boolean isSorted1(int[] arr){
        for(int i=1; i<arr.length; i++){
            if(arr[i] < arr[i-1])
                return false;
        }
        return true;
    }

    public static void reverseArray(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    // my approach but it is failed
    public static void moveZero(int[] arr){
        if(arr.length == 0)
            return;
        int slow = 0;
        int fast = 1;

        while(fast < arr.length){
            if(arr[slow] == 0){
                if(arr[fast] != 0){
                    arr[slow] = arr[fast];
                    arr[fast] = 0;
                    fast++;
                }else{
                    fast++;
                }
            }else{
                slow++;
            }
        }

    }

    // chatgpt Approach
    public static void moveZero1(int[] arr){
        int slow = 0;
        for(int fast = 0; fast<arr.length; fast++){
            if(fast != 0){
                int temp = arr[slow];
                arr[slow] = arr[fast];
                arr[fast] = temp;
                slow++;
            }
        }
    }


    // storing key value pair to know elements and their occurence
    public static HashMap<Integer, Integer> checkOccurence(int[] arr){
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<arr.length; i++){
            if(map.containsKey( arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }else{
                map.put(arr[i],1);
            }
        }
        return map;
    }


    public static int firstNonRepeatingElement(int[] arr){
        HashMap<Integer, Integer>map = new HashMap<>();
        for(int i=0; i<arr.length; i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }else {
                map.put(arr[i],1);
            }
        }
        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            if(map.get(entry.getValue()) == 1){
                return entry.getKey();
            }
        }
        return -1;
    }

    public static int firstRepeatingElement(int[] arr){
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<arr.length; i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }else{
                map.put(arr[i],1);
            }
        }
        for(int i=0; i<arr.length; i++){
            if(map.get(arr[i])>1)
                return arr[i];
        }
        return -1;
    }


    public static int highestFrequency(int[] arr){
        HashMap<Integer, Integer> map = new HashMap<>();
        int max = 0;
        for(int i=0; i<arr.length; i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }else{
                map.put(arr[i],1);
            }
        }
        for(int i=0; i<arr.length; i++){
            if(map.get(arr[i])>max){
                max = map.get(arr[i]);
            }
        }

        for(int i = 0; i < arr.length; i++){
            if(map.get(arr[i]) == max){
                return arr[i];
            }
        }

        return -1;
    }

    public static void main(String[] args) {

    }
}
