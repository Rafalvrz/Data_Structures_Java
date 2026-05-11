package com.dsa.array;

import java.util.Arrays;

/**
 * Represents an Array Data Structure with
 * common array operations.
 *
 * <p>This class demonstrates:
 * <ul>
 *     <li>Printing array elements</li>
 *     <li>Filtering even numbers</li>
 *     <li>Summing elements</li>
 *     <li>Finding the maximum value</li>
 * </ul>
 *
 * @author Rafael A
 * @version 1.0
 */
public class ArrayDS {

    public static void main(String[] args) {
        ArrayDS arrayDS = new ArrayDS();

        int[] arr = {5, 10, 15, 20, 25};

        System.out.println(arrayDS.printAll(arr));
        System.out.print("Only Even Numbers: " + Arrays.toString(arrayDS.onlyEvenNumbers(arr)));
        System.out.println("\nSum of all: " + arrayDS.sumOfAll(arr));
        System.out.println("Find max number: " + arrayDS.findMaxNumber(arr));
    }

    /**
     * Print all elements
     *
     * @param arr array to print
     * @return a string representation of the array
     * */
    public String printAll(int[] arr) {
        return ("Array: " + Arrays.toString(arr));
    }

    /**
     * 2. Print only even numbers
     *
     * @param arr the source array
     *
     * @return an array containing only even numbers
      */

    public int[] onlyEvenNumbers(int[] arr) {
        int count = 0;
        for (int num : arr) {
            if (num % 2 == 0) {
                count++;
            }
        }

        int[] evens = new int[count];

        int index = 0;
        for (int num : arr) {
            if (num % 2 == 0) {
                evens[index++] = num;
            }
        }
        return evens;
    }

    /** 3. Find the sum of all elements
     *
     * @param arr the source array
     * @return the total sum of all elements
     */
    public int sumOfAll(int[] arr) {
        int sumOfAll = 0;
        for (int num : arr) {
            sumOfAll += num;
        }
        return sumOfAll;
    }


    /** 4. Find the max number
     *
     * @param arr the source array
     * @return the largest number in the array
     */
    public int findMaxNumber(int[] arr) {
        int maxNumber = arr[0];
        for (int num : arr) {
            if (num > maxNumber) {
                maxNumber = num;
            }
        }
        return maxNumber;
    }

}


