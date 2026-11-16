package com.dsa.SolveBox.StackRptr;

/***
 * StackMin: How would you design a stack which, in addition to push and pop, has a function
 * min which returns the minimum element?
 *
 * Push, pop and min should all operate in 0(1) time.
 *
 * LI-FO
 * StackRf:
 * push() → Adds an element to the top of the stack.
 * pop() → Removes and returns the top element.
 *
 * peek() → Returns the top element without removing it.
 * isEmpty() → Checks whether the stack is empty.
 * size() → Returns the number of elements in the stack.
 *
 *
 * min() → Returns the minimum element in the stack.
 */


public class StackMin {
    public static void main(String[] args) {
        StackRf stackRf = new StackRf();
        StackRf minStack = new StackRf();

        int value = 9;
        int value1 = 5;
        int value2 = 2; //min
        int value3 = 7;
        int value4 = 10;

        System.out.println("PUSH STACK:");
        pushStack(value, stackRf, minStack);
        pushStack(value1, stackRf, minStack);
        pushStack(value2, stackRf, minStack);
        pushStack(value3, stackRf, minStack);
        pushStack(value4, stackRf, minStack);
        stackRf.printStack();
        System.out.println();
        printSzPkSMn(stackRf, minStack);
        System.out.println();

        System.out.println("POP STACK: ");
        popStack(stackRf, minStack);
        stackRf.printStack();
        System.out.println();
        printSzPkSMn(stackRf, minStack);
    }

    public static void pushStack(int value, StackRf stackRf, StackRf minStack) {
        stackRf.push(value);
        if (minStack.isEmpty() || value <= minStack.peek()) {
            minStack.push(value);
        }
    }

    public static void printSzPkSMn(StackRf stackRf, StackRf minStack) {
        if (stackRf.isEmpty()) {
            System.out.println("Stack is Empty");
        } else {
            System.out.println("Size of Stack: " + stackRf.size() + " peek: " + stackRf.peek() + " StackMin: " + minStack.peek());
        }
    }

    public static void popStack(StackRf stackRf, StackRf minStack) {
         if (stackRf.peek() == minStack.peek()) {
            minStack.pop();
        }
        stackRf.pop();
    }

}