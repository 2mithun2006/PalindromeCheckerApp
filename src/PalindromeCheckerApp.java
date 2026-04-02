import java.util.Scanner;

// Strategy Interface
interface PalindromeStrategy {
        boolean check(String input);
}

// Stack-based Strategy (LIFO)
class StackStrategy implements PalindromeStrategy {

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

        public boolean check(String input) {
                int n = input.length();
                CharStack stack = new CharStack(n);

                // Push all characters
                for (int i = 0; i < n; i++) {
                        stack.push(input.charAt(i));
                }

                // Compare while popping
                for (int i = 0; i < n; i++) {
                        if (input.charAt(i) != stack.pop()) {
                                return false;
                        }
                }

                return true;
        }
}

// Deque-based Strategy (Front & Rear comparison)
class DequeStrategy implements PalindromeStrategy {

        // Custom Deque
        class CharDeque {
                char[] deque;
                int front = -1, rear = 0, size = 0, capacity;

                CharDeque(int capacity) {
                        this.capacity = capacity;
                        deque = new char[capacity];
                }

                void insertRear(char ch) {
                        if (size == 0) {
                                front = 0;
                                rear = 0;
                        } else {
                                rear = (rear + 1) % capacity;
                        }
                        deque[rear] = ch;
                        size++;
                }

                char deleteFront() {
                        char ch = deque[front];
                        front = (front + 1) % capacity;
                        size--;
                        return ch;
                }

                char deleteRear() {
                        char ch = deque[rear];
                        rear = (rear - 1 + capacity) % capacity;
                        size--;
                        return ch;
                }

                int getSize() {
                        return size;
                }
        }

        public boolean check(String input) {
                int n = input.length();
                CharDeque deque = new CharDeque(n);

                // Insert characters
                for (int i = 0; i < n; i++) {
                        deque.insertRear(input.charAt(i));
                }

                // Compare front and rear
                while (deque.getSize() > 1) {
                        if (deque.deleteFront() != deque.deleteRear()) {
                                return false;
                        }
                }

                return true;
        }
}

// Context Class
class PalindromeContext {
        private PalindromeStrategy strategy;

        public void setStrategy(PalindromeStrategy strategy) {
                this.strategy = strategy;
        }

        public boolean execute(String input) {
                return strategy.check(input);
        }
}

// Main Class
public class PalindromeCheckerApp {

        public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);

                System.out.print("Enter a string: ");
                String input = scanner.nextLine();

                System.out.println("Choose Strategy:");
                System.out.println("1. Stack Based");
                System.out.println("2. Deque Based");

                int choice = scanner.nextInt();

                PalindromeContext context = new PalindromeContext();

                // Inject strategy at runtime
                if (choice == 1) {
                        context.setStrategy(new StackStrategy());
                } else if (choice == 2) {
                        context.setStrategy(new DequeStrategy());
                } else {
                        System.out.println("Invalid choice!");
                        scanner.close();
                        return;
                }

                boolean result = context.execute(input);

                if (result) {
                        System.out.println("The given string is a Palindrome.");
                } else {
                        System.out.println("The given string is NOT a Palindrome.");
                }

                scanner.close();
        }
}