package com.dsa.array;

import java.util.Arrays;

/**
 * Binary search:
 *  search algorithm that finds the position of a target value
 *  within a sorted array.
 *  Half of the array is eleminated during each "step".
 *      VALUE = "F"
 *      index = ?
 *            0   1   2   3   4   5   6   7  ...
 *          {"A","B","C","E","F","G","H","I" ...}
 * */

public class BinarySearch {
    public static void main(String[] args) {
        int array[] = new int[100];
        int target = 42;

        for (int i = 0; i < array.length; i++) {
            array[i] = i;
        }

        //BinarySearch
        int index = Arrays.binarySearch(array, target);
        if (index == -1){
            System.out.println(target + "Not found");
        } else {
            System.out.println("Element found at: " + index);
        }
    }

    private static int binarySearch(int [] array, int target){
        int low = 0;
        int high = array.length-1;

        while(low <= high){
            int middle = low + (high - low) / 2;
            int value = array[middle];
            System.out.println("middle: " + value);

            if (value < target) low = middle +1;
            else if(value > target)high = middle -1;
            else return middle;
        }
        return -1;//target not found
    }
}
