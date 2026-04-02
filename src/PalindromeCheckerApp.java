import java.util.Scanner;

// Custom Deque implementation using array
class CharDeque {
        private char[] deque;
        private int front, rear, size, capacity;

        public CharDeque(int capacity) {
                this.capacity = capacity;
                deque = new char[capacity];
                front = -1;
                rear = 0;
                size = 0;
        }

        // Insert at rear
        public void insertRear(char ch) {
                if (size == capacity) {
                        System.out.println("Deque Overflow");
                        return;
                }

                if (front == -1) {
                        front = 0;
                        rear = 0;
                } else {
                        rear = (rear + 1) % capacity;
                }

                deque[rear] = ch;
                size++;
        }

        // Remove from front
        public char deleteFront() {
                if (size == 0) {
                        System.out.println("Deque Underflow");
                        return '\0';
                }

                char ch = deque[front];

                if (front == rear) {
                        front = -1;
                        rear = 0;
                } else {
                        front = (front + 1) % capacity;
                }

                size--;
                return ch;
        }

        // Remove from rear
        public char deleteRear() {
                if (size == 0) {
                        System.out.println("Deque Underflow");
                        return '\0';
                }

                char ch = deque[rear];

                if (front == rear) {
                        front = -1;
                        rear = 0;
                } else {
                        rear = (rear - 1 + capacity) % capacity;
                }

                size--;
                return ch;
        }

        public int getSize() {
                return size;
        }
}

public class PalindromeCheckerApp{

        public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);

                System.out.print("Enter a string: ");
                String input = scanner.nextLine();

                int length = input.length();

                CharDeque deque = new CharDeque(length);

                // Insert all characters into deque
                for (int i = 0; i < length; i++) {
                        deque.insertRear(input.charAt(i));
                }

                boolean isPalindrome = true;

                // Compare front and rear
                while (deque.getSize() > 1) {
                        char frontChar = deque.deleteFront();
                        char rearChar = deque.deleteRear();

                        if (frontChar != rearChar) {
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