import java.util.Scanner;
class CharStack {
        private char[] stack;
        private int top;
        private int capacity;

        public CharStack(int size) {
                capacity = size;
                stack = new char[capacity];
                top = -1;
        }

        // Push operation
        public void push(char ch) {
                if (top == capacity - 1) {
                        System.out.println("Stack Overflow");
                        return;
                }
                stack[++top] = ch;
        }

        // Pop operation
        public char pop() {
                if (top == -1) {
                        System.out.println("Stack Underflow");
                        return '\0';
                }
                return stack[top--];
        }
}
public class PalindromeCheckerApp {
        public static void main(String[] args){
                Scanner scanner = new Scanner(System.in);

                System.out.print("Enter a string: ");
                String input = scanner.nextLine();

                int length = input.length();

                // Create stack of same size
                CharStack stack = new CharStack(length);

                // Push all characters into stack
                for (int i = 0; i < length; i++) {
                        stack.push(input.charAt(i));
                }

                // Compare by popping from stack
                boolean isPalindrome = true;

                for (int i = 0; i < length; i++) {
                        char poppedChar = stack.pop();
                        if (input.charAt(i) != poppedChar) {
                                isPalindrome = false;
                                break;
                        }
                }

                // Output result
                if (isPalindrome) {
                        System.out.println("The given string is a Palindrome.");
                } else {
                        System.out.println("The given string is NOT a Palindrome.");
                }

                scanner.close();


        }
}
