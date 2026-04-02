import java.util.Scanner;

// Service class (Encapsulation)
class PalindromeChecker {

        // Method to check palindrome
        public boolean checkPalindrome(String input) {

                // Convert string to char array
                char[] chars = input.toCharArray();

                int start = 0;
                int end = chars.length - 1;

                // Two-pointer logic
                while (start < end) {
                        if (chars[start] != chars[end]) {
                                return false;
                        }
                        start++;
                        end--;
                }

                return true;
        }
}

public class PalindromeCheckerApp {

        public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);

                System.out.print("Enter a string: ");
                String input = scanner.nextLine();

                // Create object of service class
                PalindromeChecker checker = new PalindromeChecker();

                // Call method
                boolean result = checker.checkPalindrome(input);

                // Output
                if (result) {
                        System.out.println("The given string is a Palindrome.");
                } else {
                        System.out.println("The given string is NOT a Palindrome.");
                }

                scanner.close();
        }
}