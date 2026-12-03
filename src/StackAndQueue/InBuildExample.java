package StackAndQueue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java. util.*;
public class InBuildExample {
    public static void main(String[] args) {
        Stack<Integer> stack= new Stack<>();

        stack.push(23);
        stack.push(1);
        stack.push(3);
        stack.push(34);
        System.out.println(stack.pop());
        System.out.println(" Stack is "+stack);

        Queue<Integer> queue = new LinkedList<>();

        queue.add(3);
        queue.add(6);
        queue.add(9);
        queue.add(12);
        queue.add(15);

        System.out.println("Peek value of queue is "+queue.peek());
        System.out.println("queue remove is "+ queue.remove());
        System.out.println("Queue is + "+ queue);


        Deque<Integer> deque = new ArrayDeque<>();
        deque.add(3);
        deque.addFirst(4);
        deque.addLast(5);
        deque.add(4);
        System.out.println("Deque remove "+ deque.remove());
        System.out.println("Deque remove From first"+ deque.removeFirst());
        System.out.println("Deque remove From Last"+ deque.removeLast());
    }
}
