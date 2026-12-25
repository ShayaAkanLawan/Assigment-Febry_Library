package demo;

import stack.InfixToPostfix;
import stack.Stack;

public class MainStack {
    public static void main(String[] args) {
        Stack stack = new Stack();
        stack.push('A');
        stack.push('B');
        stack.push('C');

        System.out.println("Peek stack: " + stack.peek());
        System.out.println("Pop stack: " + stack.pop());

        String infix = "(A+B)*C-D/E^F";
        System.out.println("Infix  : " + infix);
        System.out.println("Postfix: " + InfixToPostfix.convert(infix));
    }
}
