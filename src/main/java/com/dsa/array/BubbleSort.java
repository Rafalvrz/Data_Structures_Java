package com.dsa.array;

import java.util.Arrays;

/**
 * This class provides an implementation of the Bubble Sort Algorithm.
 * It sorts an array of integers in asceending order.
 *
 * Example: If the input array is [5, 3, 8, 1, 2], the algorithm will first compare 5 and 3,
 * then swap them. It continues comparing and swapping until the largest element (8) is at
 * the end. It then repeats for the remaining elements until the entire array is sorted.
 */
public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 1, 2};
        System.out.println(Arrays.toString(arr));
        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    /**
     *Sorts an integer array in ascending order using the Bubble Sort algorithm.
     * In each pass, adjacents elements are compared and swapped if out of order.
     *
     * The outer loops run (length -1) times and the inner loop runs (length -i -1) to avoid
     * going out of bounds, since the largest elements settle at the end.
     *
     * Althouth simple, Bubble Sort has 0(n^2) and is best for small or educational educational examples.
     *
     * @param arr The integer array to be sorted.
     */
    public static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }

}