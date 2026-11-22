package com.dsa.hashSet;

import java.util.HashSet;
import java.util.Set;

/**
 * HashSet stores unique elements.
 *
 * Duplicate elements are not allowed.
 * The order of elements is not guaranteed.
 */
public class HashSetRptr {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>();
        //add() --→ add an element
        set.add(10);
        set.add(11);
        set.add(12);
        set.add(13);
        set.add(14);
        set.add(15);
        set.add(15);

        showAllSet(set);
        System.out.println();

        //remove() --→ remove an element
        System.out.println("Remove: 11, 14 " + set.remove(11) + "  " + set.remove(14));

        System.out.println(set);

        //contains() --→ check if an element exists
        System.out.println("Contains 10: " + set.contains(10));
        //isEmpty() --→ check if empty
        System.out.println("IsEmpty: " + set.isEmpty());
        //size() --→ number of elements
        System.out.println("Size: " + set.size());
    }

    public static void showAllSet(Set<Integer> set) {
        for (Integer value : set) {
            System.out.print(value + "  ");
        }
    }
}
