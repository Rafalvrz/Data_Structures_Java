package com.dsa.List;

import java.util.ArrayList;
import java.util.List;

public class BigO_Lists {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList();

        list.add(10);
        list.add(20);
        list.add(30);

        // O(1) Direct access
        System.out.println(list.get(1));

        // O(n) We need to find the value
        System.out.println(list.contains(30));
    }
}
