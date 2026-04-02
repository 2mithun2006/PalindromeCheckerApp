import java.util.Scanner;

// Custom Stack
class CharStack {
        char[] stack;
        int top = -1;

        CharStack(int size) {
                stack = new char[size];
        }

        void push(char ch) {
                stack[++top] = ch;
        }

        char pop() {
                return stack[top--];
        }
}

public class PalindromeCheckerApp {

        // Method 1: Two Pointer
        public static boolean twoPointerCheck(String input) {
                int start = 0, end = input.length() - 1;

                while (start < end) {
                        if (input.charAt(start) != input.charAt(end)) {
                                return false;
                        }
                        start++;
                        end--;
                }
                return true;
        }

        // Method 2: Stack
        public static boolean stackCheck(String input) {
                int n = input.length();
                CharStack stack = new CharStack(n);

                for (int i = 0; i < n; i++) {
                        stack.push(input.charAt(i));
                }

                for (int i = 0; i < n; i++) {
                        if (input.charAt(i) != stack.pop()) {
                                return false;
                        }
                }
                return true;
        }

        // Method 3: Recursion
        public static boolean recursiveCheck(String str, int start, int end) {
                if (start >= end) return true;

                if (str.charAt(start) != str.charAt(end)) return false;

                return recursiveCheck(str, start + 1, end - 1);
        }

        public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);

                System.out.print("Enter a string: ");
                String input = scanner.nextLine();

                // Two Pointer Timing
                long start1 = System.nanoTime();
                boolean result1 = twoPointerCheck(input);
                long end1 = System.nanoTime();

                // Stack Timing
                long start2 = System.nanoTime();
                boolean result2 = stackCheck(input);
                long end2 = System.nanoTime();

                // Recursive Timing
                long start3 = System.nanoTime();
                boolean result3 = recursiveCheck(input, 0, input.length() - 1);
                long end3 = System.nanoTime();

                // Output Results
                System.out.println("\n=== Results ===");

                System.out.println("Two Pointer: " + (result1 ? "Palindrome" : "Not Palindrome")
                        + " | Time: " + (end1 - start1) + " ns");

                System.out.println("Stack: " + (result2 ? "Palindrome" : "Not Palindrome")
                        + " | Time: " + (end2 - start2) + " ns");

                System.out.println("Recursion: " + (result3 ? "Palindrome" : "Not Palindrome")
                        + " | Time: " + (end3 - start3) + " ns");

                scanner.close();
        }
}