package StackAndQueue;

import java.util.Stack;

public class InBuildExample {
    public static void main(String[] args) {
        Stack<Integer> stack= new Stack<>();

        stack.push(23);
        stack.push(1);
        stack.push(3);
        stack.push(34);
        System.out.println(stack.pop());
        System.out.println(stack);

    }
}
