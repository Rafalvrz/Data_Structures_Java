package com.dsa.array;

/**
 *
 * This class represents a Linear search
 *
 * <p>Linear search is a simple searching algorithm
 * that checks each element in the array one by one
 * until the target value is found.</p>

 <p>Exampple ...</p>
 *<pre>
 *     Target = 2
 *
 *     index: 0,1,2,3
 *     Array: 1,2,3,4
 *
 *     Step 1 --> array[0] = 1 -> not found
 *     Step 2 --> array[1] = 2 -> Target found
 *
 *     Result = 2
 *</pre>
 */
public class LinearSearch {

    /**
     * main method executes a demostration od the linear search algorithm.
     *
     * It creates an array integers, specifies a target, calls the search method and prints the result to the console.
     */
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 10};
        int target = 5;

        int index = linearSearch(arr, target);

        if (index != -1) {
            System.out.println("Index number is: " + index);
        } else {
            System.out.println("Number not found");
        }
    }

    /**
     * Performs a linear search on the given array to find the target value.
     *
     * @param arr Array of integers to search in.
     * @param target the integer value to find in the array.
     * @return the index of the target if found, otherwise -1
     */

    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
}
