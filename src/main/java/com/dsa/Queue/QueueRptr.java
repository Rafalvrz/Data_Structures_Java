package com.dsa.Queue;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Queue = FIFO (First In, First Out)
 * <p>
 * offer() → add an element
 * poll() → remove the first element
 * peek() → see the first element
 * isEmpty()
 * size()
 */

public class QueueRptr {
    public static void main(String[] args) {
        Deque<Integer> queue = new ArrayDeque<>();

        //offer
        System.out.println("OFFER --> add");
        queue.offer(10); //First in, First out
        queue.offer(20);
        queue.offer(50);
        queue.offer(60);
        queue.offer(70);

        showQueue(queue);

        //poll
        System.out.println("POLL ---> remove");
        System.out.println("1: " + queue.poll());
        System.out.println("2: " + queue.poll());

        //peek
        System.out.println("PEEK");
        System.out.println(queue.peek());

        //isEmpty
        System.out.println("Is empty: " + queue.isEmpty());

        //size
        System.out.println("Size: " + queue.size());

        showQueue(queue);
    }
    public static void showQueue(Deque<Integer> queue) {
        for(Integer value : queue){
            System.out.println(value);
        }
    }
}
