package arrayprograms;  

import java.util.*;     
public class stack {   

    public static void main(String[] args) {
        // Creating a Stack of type String
        Stack<String> Stack1 = new Stack<String>();

        // Adding elements to the stack using add()
        // Note: add() adds elements to the end of the stack
        Stack1.add("welcome");
        Stack1.add("one");
        Stack1.add("seven");
        Stack1.add("three");

        // Printing the entire stack
        // Output: Stack: [welcome, one, seven, three]
        System.out.println("Stack: " + Stack1);

        // Creating an iterator to iterate through the stack
        Iterator<String> value = Stack1.iterator();
        System.out.println("Iterator values are:");

        // Iterating and printing each element in the stack
        while (value.hasNext()) {
            System.out.println(value.next());
        }
    }
}
