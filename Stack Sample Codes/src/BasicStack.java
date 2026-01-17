// ========================================
// FILE: BasicStack.java
// Basic Stack Implementation using Array
// ========================================

public class BasicStack {
    private int[] arr;
    private int top;
    private int capacity;
    
    // Constructor to initialize stack
    public BasicStack(int size) {
        arr = new int[size];
        capacity = size;
        top = -1;
    }
    
    // Push element to stack - O(1)
    public void push(int item) {
        if (isFull()) {
            System.out.println("Stack Overflow! Cannot push " + item);
            return;
        }
        arr[++top] = item;
        System.out.println("Pushed: " + item);
    }
    
    // Pop element from stack - O(1)
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow!");
            return -1;
        }
        return arr[top--];
    }
    
    // Peek at top element without removing - O(1)
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return -1;
        }
        return arr[top];
    }
    
    public boolean isEmpty() {
        return top == -1;
    }
    
    public boolean isFull() {
        return top == capacity - 1;
    }
    
    public int size() {
        return top + 1;
    }
    
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return;
        }
        System.out.print("Stack: ");
        for (int i = 0; i <= top; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    
    // Main method for testing
    public static void main(String[] args) {
        BasicStack stack = new BasicStack(5);
        
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.display();
        
        System.out.println("Top element: " + stack.peek());
        System.out.println("Popped: " + stack.pop());
        stack.display();
        
        System.out.println("Size: " + stack.size());
    }
}