package com.dsa.array;

import java.util.Arrays;

/**
 * Binary Search
 *
 * <p>Binary search is an efficient searching algorithm used
 * to find the position of a target value within a sorted array.</p>
 *
 * <p>The algorithm works by repeatedly dividing the search
 * range in half. After each comparison, one half of the
 * array is eliminated from the search.</p>
 *
 * <p>Requirements:</p>
 * <ul>
 *     <li>The array must be sorted.</li>
 * </ul>
 *
 * <p>Search Process:</p>
 *
 * <pre>
 * VALUE = "F"
 *
 * Index:   0   1   2   3   4   5   6   7
 * Array: {"A","B","C","E","F","G","H","I"}
 *
 * Step 1:
 * left = 0     right = 7
 *
 * middle = (0 + 7) / 2 = 3
 * Array[3] = "E"
 * "F" > "E"
 *
 * Eliminate left half:
 * {"A","B","C","E"}
 *  Index:   0   1   2   3
 *  Array: {"A","B","C","E"}
 *
 * Remaining:
 * {"F","G","H","I"}
 *  Index:    4   5   6   7
 *  Array:  {"F","G","H","I"}
 * --------------- Step 2: --------------------
 * left = 4
 * right = 7
 *
 * middle = (4 + 7) / 2 = 5
 * Array[5] = "G"
 *
 * "F" < "G"
 *
 * Eliminate right half:
 *  Index:    5   6   7
 *  Array:  {"G","H","I"}
 *
 * Remaining:
 *  Index:    4
 *  Array:  {"F"}
 *
 * -----------------------------------
 *
 * Step 3:
 * left = 4
 * right = 4
 *
 * middle = (4 + 4) / 2 = 4
 * Array[4] = "F"
 *
 * Target found.
 *
 * Result -> index = 4
 * </pre>
 */

public class BinarySearch {

    public static void main(String[] args) {
        int array[] = new int[10];
        int target = 6;

        for (int i = 0; i < array.length; i++) {
            array[i] = i;
        }

        //BinarySearch
        int index = binarySearch(array, target);
        if (index == -1){
            System.out.println(target + "Not found");
        } else {
            System.out.println("Element found at: " + index);
        }
    }

    private static int binarySearch(int[] array, int target){
        int low = 0;
        int high = array.length - 1;
        while(low <= high){
            int middle = low + (high - low) / 2;
            int value = array[middle];
            System.out.println("middle: " + value);
            if (value < target){
                low = middle + 1;
            }
            else if(value > target){
                high = middle - 1;
            }
            else {
                return middle;
            }
        }
        // target not found
        return -1;
    }
}
