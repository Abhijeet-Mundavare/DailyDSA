package com.dsa.december;

public class Day5 {

    public static int[] prefixSum(int[] arr){
        int[] returningArr = new int[arr.length];
        int sum = arr[0];
        returningArr[0] = arr[0];
        for(int i=1; i<arr.length; i++){

             sum += arr[i];
             returningArr[i] = sum;
        }
        return returningArr;
    }

    static void main(String[] args) {

    }
}
