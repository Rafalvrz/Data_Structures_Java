package com.dsa.List;

import java.util.LinkedList;
import java.util.List;

/***
 *            List
 *              ↑
 *              │ implements
 *              │
 *            LinkedList
 *
 *       fruits
 *       ↓
 *       head
 *       ↓
 *      ┌───────┐    ┌────────┐      ┌────────┐    ┌────────────┐
 *      │ Apple │ ⇄  │ Banana │  ⇄  │ Orange │ ⇄  │ Watermelon │
 *      └───────┘    └────────┘      └────────┘    └────────────┘
 *                                   ↑
 *                                  tail
 */
public class LinkedListRptr {
    public static void main(String[] args) {
        List <String> fruits = new LinkedList<>();

        //1. Add a new element
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Watermelon");

        //Add at a specific position:
        fruits.add(1,"Pineapple");
        System.out.println("Add: " + fruits);

        //2. Get a specific element
        System.out.println("Get: " + fruits.get(1));

        //3. Set replace the value
        fruits.set(1,"Strawberry");
        System.out.println("Set: " + fruits);

        //4. Contains
        System.out.println("Contains: Strawberry " + fruits.contains("Strawberry"));

        //5. Size of List
        System.out.println("Size: " + fruits.size());

        //6. Remove (Delete)
        fruits.remove("Strawberry");
        fruits.remove(2);
        System.out.println("Remove: " + fruits);
    }
}
