import java.util.Scanner;

// Node class for Singly Linked List
class Node {
        char data;
        Node next;

        public Node(char data) {
                this.data = data;
                this.next = null;
        }
}

public class PalindromeCheckerApp {

        // Insert node at end
        public static Node insert(Node head, char data) {
                Node newNode = new Node(data);

                if (head == null) {
                        return newNode;
                }

                Node temp = head;
                while (temp.next != null) {
                        temp = temp.next;
                }

                temp.next = newNode;
                return head;
        }

        // Reverse linked list
        public static Node reverse(Node head) {
                Node prev = null;
                Node current = head;
                Node next;

                while (current != null) {
                        next = current.next;
                        current.next = prev;
                        prev = current;
                        current = next;
                }

                return prev;
        }

        // Palindrome check using linked list
        public static boolean isPalindrome(Node head) {
                if (head == null || head.next == null) {
                        return true;
                }

                // Step 1: Find middle using fast & slow pointer
                Node slow = head;
                Node fast = head;

                while (fast != null && fast.next != null) {
                        slow = slow.next;
                        fast = fast.next.next;
                }

                // Step 2: Reverse second half
                Node secondHalf = reverse(slow);

                // Step 3: Compare first half and reversed second half
                Node firstHalf = head;
                Node tempSecond = secondHalf;

                while (tempSecond != null) {
                        if (firstHalf.data != tempSecond.data) {
                                return false;
                        }
                        firstHalf = firstHalf.next;
                        tempSecond = tempSecond.next;
                }

                return true;
        }

        public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);

                System.out.print("Enter a string: ");
                String input = scanner.nextLine();

                Node head = null;

                // Convert string to linked list
                for (int i = 0; i < input.length(); i++) {
                        head = insert(head, input.charAt(i));
                }

                // Check palindrome
                if (isPalindrome(head)) {
                        System.out.println("The given string is a Palindrome.");
                } else {
                        System.out.println("The given string is NOT a Palindrome.");
                }

                scanner.close();
        }
}