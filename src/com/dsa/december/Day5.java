package com.dsa.december;

public class Day5 {
    // Day 5
    // Below code is belong to prefix sum where i return prefix sum's stored array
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

    // Range sum Query
    public static int rangeSumUsingPrefixSum(int[] prefix,int left,int right){
        if(left == 0)
            return prefix[right];

        return prefix[right] - prefix[left-1];
    }

    // equilibrium Index means that index where left side sum should equals to right side sum
    // this one is my approach
    public static int equilibriumIndex(int[] array){
        int totalSum = 0;
        for(int i=0; i<array.length; i++){
            totalSum += array[i];
        }

        int leftSum = 0;

        for(int i=0; i<array.length; i++){
            int rightSum = totalSum - leftSum - array[i];
            if(rightSum == leftSum){
                return i;
            }
            leftSum += array[i];

        }
        return -1;
    }


    // this below approach is from chatgpt for same question which is mentioned below
    // find equilibrium Index
    public static int equilibriumIndexWithPrefixSum(int[] prefixSumArr){
        int totalSum = prefixSumArr[prefixSumArr.length-1];

        for(int i=0; i<prefixSumArr.length; i++){
            int leftSum = (i == 0) ? 0 : prefixSumArr[i - 1];
            int rightSum = totalSum - prefixSumArr[i];
            if(leftSum == rightSum)
                return i;
        }
        return -1;
    }

    public static void main(String[] args) {

    }
}
