import java.util.Scanner;

public class PalindromeCheckerApp {

        public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);

                System.out.print("Enter a string: ");
                String input = scanner.nextLine();

                // Step 1: Normalize string
                // Remove spaces and convert to lowercase
                String normalized = input.replaceAll("\\s+", "").toLowerCase();

                // Step 2: Convert to char array
                char[] chars = normalized.toCharArray();

                // Step 3: Two-pointer check
                int start = 0;
                int end = chars.length - 1;
                boolean isPalindrome = true;

                while (start < end) {
                        if (chars[start] != chars[end]) {
                                isPalindrome = false;
                                break;
                        }
                        start++;
                        end--;
                }

                // Step 4: Output result
                if (isPalindrome) {
                        System.out.println("The given string is a Palindrome (ignoring case & spaces).");
                } else {
                        System.out.println("The given string is NOT a Palindrome.");
                }

                scanner.close();
        }
}