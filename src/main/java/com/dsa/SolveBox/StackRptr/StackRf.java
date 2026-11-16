package com.dsa.SolveBox.StackRptr;

import com.dsa.SolveBox.StackRptr.Node;

public class StackRf {
    private Node top;
    private int size;

    //push
    public void push(int value) {
        Node newNode = new Node();
        newNode.value = value;
        newNode.next = top;

        top = newNode;
        size++;
    }

    //pop
    public int pop() {
        if (top != null) {
            Node temp = top;
            top = top.next;
            size--;
            return temp.value;
        }
        return -1;
    }

    //peek
    public int peek() {
        if (top != null) {
            return top.value;
        }
        return -1;
    }

    //isEmpty
    public boolean isEmpty() {
        if (top == null) {
            return true;
        }
        return false;
    }

    //size
    public int size() {
        return size;
    }

    //printStack
    public void printStack() {
        Node current = top;

        while (current != null) {
            System.out.println("|" + current.value + "|" );
            current = current.next;
        }
    }
}
