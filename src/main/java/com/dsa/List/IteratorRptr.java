package com.dsa.List;

import java.util.ArrayList;
import java.util.List;

import java.util.Iterator;

public class IteratorRptr {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList();
        list.add(30);
        list.add(31);
        list.add(32);
        list.add(33);
        list.add(34);
        list.add(35);

        Iterator<Integer> it = list.iterator();
        while(it.hasNext()){
            System.out.println("List: " + it.next());
        }



    }
}
