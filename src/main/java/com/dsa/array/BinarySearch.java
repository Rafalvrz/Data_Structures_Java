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
        int array[] = new int[100];
        int target = 42;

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
        int high = array.length - 1; // 100 - 1 = 99

        while(low <= high){
            // 0 <= 99 = true
            // 0 <= 48 = true
            // 25 <= 48 = true
            // 37 <= 48 = true

            int middle = low + (high - low) / 2;
            // 0 + (99 - 0) / 2 = 49
            // 0 + (48 - 0) / 2 = 24
            // 25 + (48 - 25) / 2 = 36
            // 37 + (48 - 37) / 2 = 42

            int value = array[middle];
            // array[49] = 49
            // array[24] = 24
            // array[36] = 36
            // array[42] = 42

            System.out.println("middle: " + value);

            if (value < target){
                low = middle + 1;
                // 24 < 42 = true
                // low = 24 + 1 = 25
                // 36 < 42 = true
                // low = 36 + 1 = 37
            }

            else if(value > target){
                high = middle - 1;
                // 49 > 42 = true
                // high = 49 - 1 = 48
            }

            else {
                return middle;
                // 42 == 42
                // target found
            }
        }

        // target not found
        return -1;
    }
}
