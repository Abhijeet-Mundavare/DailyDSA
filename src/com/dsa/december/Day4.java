package com.dsa.december;

public class Day4 {

    // Question is find average of each window size

    public static double[] findAverages(int[] arr, int size){
        double[] returningArray = new double[arr.length-size+1];
        int k = 1;
        int sum = 0;
        for(int i=0; i<size; i++){
            sum +=arr[i];

        }

        returningArray[0] = sum/(double)size;

        for(int i=size; i<arr.length; i++){
            sum -= arr[i-size];
            sum += arr[i];


                returningArray[k] = sum/(double)size;
                k++;

        }
        return returningArray;
    }


    public static void main(String[] args) {

    }
}
