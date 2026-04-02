import java.util.Scanner;

// Custom Stack (LIFO)
class CharStack {
        private char[] stack;
        private int top;
        private int capacity;

        public CharStack(int size) {
                capacity = size;
                stack = new char[capacity];
                top = -1;
        }

        public void push(char ch) {
                if (top == capacity - 1) {
                        System.out.println("Stack Overflow");
                        return;
                }
                stack[++top] = ch;
        }

        public char pop() {
                if (top == -1) {
                        System.out.println("Stack Underflow");
                        return '\0';
                }
                return stack[top--];
        }
}

// Custom Queue (FIFO)
class CharQueue {
        private char[] queue;
        private int front, rear, size, capacity;

        public CharQueue(int capacity) {
                this.capacity = capacity;
                queue = new char[capacity];
                front = 0;
                rear = -1;
                size = 0;
        }

        public void enqueue(char ch) {
                if (size == capacity) {
                        System.out.println("Queue Overflow");
                        return;
                }
                rear = (rear + 1) % capacity;
                queue[rear] = ch;
                size++;
        }

        public char dequeue() {
                if (size == 0) {
                        System.out.println("Queue Underflow");
                        return '\0';
                }
                char ch = queue[front];
                front = (front + 1) % capacity;
                size--;
                return ch;
        }
}

public class PalindromeCheckerApp {
        public static void main(String[] args){
                Scanner scanner = new Scanner(System.in);

                System.out.print("Enter a string: ");
                String input = scanner.nextLine();

                int length = input.length();

                CharStack stack = new CharStack(length);
                CharQueue queue = new CharQueue(length);

                // Push to stack and enqueue to queue
                for (int i = 0; i < length; i++) {
                        char ch = input.charAt(i);
                        stack.push(ch);     // LIFO
                        queue.enqueue(ch);  // FIFO
                }

                boolean isPalindrome = true;

                // Compare dequeue (queue) vs pop (stack)
                for (int i = 0; i < length; i++) {
                        char fromQueue = queue.dequeue();
                        char fromStack = stack.pop();

                        if (fromQueue != fromStack) {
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
