package com.dsa.List.Generics;

import java.util.ArrayList;
import java.util.List;

/***
 * Generics allow a class, method, or data structure
 *      to work with different types
 *           without rewriting the code.
 *
 * <T>
 *     T represents a type that will be specified later.
 */

public class GenericsRptr {
    public static void main(String[] args) {
        //Integer
        BoxGenericRptr<Integer> integerBox = new BoxGenericRptr<>();
        integerBox.set(10);
        System.out.println("integerBox: " + integerBox.get());

        //String
        BoxGenericRptr<String> stringBox = new BoxGenericRptr<>();
        stringBox.set("Hello World");
        System.out.println("stringBox: " + stringBox.get());

        /***
         * List is a generic interface.
         *
         * List<Integer>
         *      ↑
         *      E = Integer
         *
         * It means the list can only store Integer values.
         */

        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        System.out.println("list: " + list);

    }
}
