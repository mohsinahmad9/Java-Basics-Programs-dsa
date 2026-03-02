import java.io.*;
import java.util.*;

class NandiniStackPractice{
  
    public static void main(String[] args)
    {
        // Default initialization of Stack
        Stack stack1 = new Stack();

        // Initialization of Stack using Generics
        Stack<String> stack2 = new Stack<String>();

        // pushing the elements
        stack1.push("I");
        stack1.push("am");
        stack1.push("The Best");

        stack2.push("Learning");
        stack2.push("DSA");
        stack2.push("at Credible Academy");

        // Printing the Stack Elements
        System.out.println(stack1);
        System.out.println(stack2);
    }
}