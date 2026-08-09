package com.dsa.array;

import java.util.Arrays;

/**
 * Insertion Sort is a sorting algorithm that builds the sorted array
 * one element at a time.
 *
 * The algorithm takes the current element (key), compares it with
 * the elements before it, moves larger elements one position to the right,
 * and then inserts the key into its correct position.
 *
 * Example:
 * [1, 3, 2]
 *
 * 1 > 3 → false
 * 3 > 2 → true
 *
 * [1, 3, 3]   move 3
 * [1, 2, 3]   insert 2
 */

public class InsertionSort {
    public static void main(String[] args) {
        int[] arr = {1,3,2};
        System.out.println(Arrays.toString(arr));
        insertionSort(arr);
    }

    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int index = i;

            while (index > 0 && arr[index - 1] > key) {
                arr[index] = arr[index - 1];
                index--;
            }
            arr[index] = key;
            System.out.println(Arrays.toString(arr));
        }
    }

}