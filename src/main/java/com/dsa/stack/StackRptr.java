package com.dsa.stack;

import java.util.ArrayDeque;
import java.util.Deque;//It´s an interface

//Last In, First Out

public class StackRptr {
    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<Integer>();

        //push
        System.out.println("PUSH");
        stack.push(45);
        stack.push(44);
        stack.push(43);
        stack.push(42);
        stack.push(41);

        showAll(stack);

        //top ---> peek(Vistazo)
        System.out.println("TOP --> PEEK");
        System.out.println(stack.peek());

        //pop
        System.out.println("POP");
        System.out.println("1: " + stack.pop());
        System.out.println("2: " + stack.pop());

        //isEmpty
        System.out.println("Is Empty: " + stack.isEmpty());

        //size
        System.out.println("Size: " + stack.size());
        showAll(stack);
    }

    public static void showAll(Deque<Integer> stack) {
        for(Integer value : stack) {
            System.out.println(value + " ");
        }
    }

}
