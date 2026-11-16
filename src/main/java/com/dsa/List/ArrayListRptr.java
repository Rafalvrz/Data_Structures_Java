package com.dsa.List;

import java.util.ArrayList;
import java.util.List;

/***
 *          List
 *            ↑
 *            │ implements
 *            │
 *          ArrayList
 *
 *          nums
 *            ↓
 *          Array
 *          ┌────┬────┬────┬────┐
 *          │ 10 │ 20 │ 30 │ 40 │
 *          └────┴────┴────┴────┘
 */

public class ArrayListRptr {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>();

        //1. Add a new element.
        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);
        System.out.println("Add: " + nums);

        for (int i = 0; i < nums.size(); i++) {
            System.out.println("For loop: " + nums.get(i));
        }

        // Add at a specific position
        nums.add(0,5);
        nums.add(2,90);
        System.out.println("Add in Specific: " + nums);

        //2. Get a specific element
        System.out.println("Get: " + nums.get(2));
        System.out.println("Get: " + nums.get(0));

        //3. Set replace an element with a new value
        nums.set(0,200);
        nums.set(2,50);
        System.out.println("Set (replace): " + nums);

        //4. Contains
        System.out.println("Contains: " + nums.contains(20));

        //5. Size of List
        System.out.println("Size:" + nums.size());

        //6. Remove (Delete)
        nums.removeFirst();
        nums.remove(1);
        nums.remove(nums.size()-3); // Remove the element three positions from the end
        nums.removeLast();
        System.out.println("Remove: " + nums);


    }
}
