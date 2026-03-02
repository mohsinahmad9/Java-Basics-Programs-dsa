import java.util.*;

class ReverseWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = sc.next();

        Stack<Character> stack = new Stack<>();

        // Push each character into the stack
        for (char c : word.toCharArray()) {
            stack.push(c);
        }

        // Pop characters to get reversed word
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        System.out.println("Reversed word: " + reversed.toString());
    }
}