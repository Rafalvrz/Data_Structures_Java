package com.dsa.array;

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = {8, 5, 1, 3, 2};
        System.out.println(Arrays.toString(arr));
        bubbleSort(arr);
    }

    public static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {//2,1
                    int temp = arr[j + 1];//1

                    arr[j + 1] = arr[j];//[,2]
                    arr[j] = temp;//[1,2]

                    System.out.println(Arrays.toString(arr));
                }
            }
        }
    }

}