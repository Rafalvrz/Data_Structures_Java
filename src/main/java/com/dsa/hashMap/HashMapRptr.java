package com.dsa.hashMap;

import java.util.HashMap;
import java.util.Map;

/**
 * HashMap:
 *      A HashMap stores data as "Key-Value" pairs.
 *
 * Key   → used to identify the data.
 * Value → the data associated with the key.
 *
 * Example:
 * "I"   → "one"
 * "II"  → "two"
 * "III" → "three"
 *
 * Each key must be unique.
 * If we add a value using an existing key, the old value is replaced.
     * Example:
     * map.put("I", "one");
     * map.put("I", "ONE");
 *
 * Result:
 * "I" → "ONE"
 */

public class HashMapRptr {
    public static void main(String[] args) {

        Map<String, String> map = new HashMap<String, String>();

        //put --> Insert elements
        map.put("I", "one");
        map.put("II", "two");
        map.put("III", "three");
        map.put("IV", "four");
        map.put("V", "five");

        System.out.println();
        System.out.println("Size: " + map.size());
        System.out.println("EntrySet(): " + map.entrySet());
        //get --> Retrieve values
        System.out.println("Get(): " + map.get("I"));

        System.out.println();
        //remove() --> Remove entries
        System.out.println("Remove(): " + map.remove("I") + "  " + map.remove("II"));
        System.out.println("EntrySet(): " + map.entrySet());

        //containsKey() --> Check whether a key exists
        System.out.println("ContainsKey III: " + map.containsKey("III"));
        //containsValue() --> Check whether a value exists
        System.out.println("ContainsValue three: " + map.containsValue("three"));
        //keySet() --> Get all keys
        System.out.println("Key set: " + map.keySet());
        //values() --> Get all values
        System.out.println("Values: " + map.values());
        //entrySet() --> Get key-value pairs
        System.out.println("EntrySet(): " + map.entrySet());
    }
}
