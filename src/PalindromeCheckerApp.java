import java.util.Scanner;
public class PalindromeCheckerApp {
        public static void main(String[] args){

                Scanner scanner = new Scanner(System.in);

                // Input from user
                System.out.print("Enter a string: ");
                String input = scanner.nextLine();

                // Step 1: Reverse the string using loop
                String reversed = "";

                for (int i = input.length() - 1; i >= 0; i--) {
                        reversed = reversed + input.charAt(i);
                }

                // Step 2: Compare original and reversed
                if (input.equals(reversed)) {
                        System.out.println("The string is a PALINDROME.");
                } else {
                        System.out.println("The string is NOT a palindrome.");
                }

                // Step 3: Display reversed string
                System.out.println("Reversed string: " + reversed);

                scanner.close();

        }
}
