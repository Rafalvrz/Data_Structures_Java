package com.dsa.array;

import java.util.Arrays;

/***
 *              QUICKSORT
 *            [7,2,9,4,3,8,5]
 *                  │
 elegir pivot
 *                  │ pivot = 5
 *                  ▼
 *         [2,4,3] [5] [9,8,7]
 *          │       │       │
 *          │       X       │
 *          ▼               ▼
 *      Quicksort        Quicksort
 *          │               │
 *          ▼               ▼
 *       menores         mayores
 *       [2,3,4]         [7,8,9]
 *          │               │
 *          └───────┬───────┘
 *                  ▼
 *           [2,3,4,5,7,8,9]
 */
public class Quicksort {
    public static void main(String[] args) {
        int[] arr = {7, 2, 9, 4, 3, 8, 5,1,23,100};
        System.out.println("Original: " + Arrays.toString(arr));
        quickSort(arr, 0, arr.length - 1);
        System.out.println("Sorted: " + Arrays.toString(arr));
    }

    /**
     * Sorts the specified portion of the array using QuickSort.
     *
     * <p>The method partitions the array around a pivot and then
     * recursively sorts the left and right portions.</p>
     *
     * @param arr  the array to sort
     * @param low  the starting index of the portion to sort
     * @param high the ending index of the portion to sort
     */
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            System.out.println("Pivot: " + pivotIndex);
            quickSort(arr, low, pivotIndex - 1);
            System.out.println("Abajo: " + Arrays.toString(arr));
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    /**
     * Partitions the array around the last element, which is used as the pivot.
     *
     * <p>Elements smaller than the pivot are moved to the left.
     * After the loop, the pivot is placed between the smaller and larger elements.</p>
     *
     * @param arr  the array being partitioned
     * @param low  the starting index
     * @param high the ending index; this element is used as the pivot
     * @return the final index of the pivot
     */
    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];//last value
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}
