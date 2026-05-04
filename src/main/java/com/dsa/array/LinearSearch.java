package com.dsa.array;

/**
 *
 */
public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 10};
        int value = 1;

        int index = linearSearch(arr, value);

        if (index != -1) {
            System.out.println("Index number is: " + index);
        } else {
            System.out.println("Number not found");
        }
    }

    public static int linearSearch(int[] arr, int value) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                return i;
            }
        }
        return -1;
    }
}
