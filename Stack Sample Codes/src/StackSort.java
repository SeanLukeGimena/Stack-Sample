// ========================================
// FILE: StackSort.java
// Sort Stack using Recursion - O(n²)
// ========================================

import java.util.Stack;

public class StackSort {
    
    // Sort stack using recursion
    public static void sortStack(Stack<Integer> stack) {
        if (!stack.isEmpty()) {
            // Remove top element
            int temp = stack.pop();
            
            // Recursively sort remaining stack
            sortStack(stack);
            
            // Insert the removed element in sorted order
            sortedInsert(stack, temp);
        }
    }
    
    // Insert element in sorted order (ascending from bottom to top)
    private static void sortedInsert(Stack<Integer> stack, int element) {
        // Base case: stack is empty or element is greater than top
        if (stack.isEmpty() || element > stack.peek()) {
            stack.push(element);
            return;
        }
        
        // Remove top element
        int temp = stack.pop();
        
        // Recursively insert element
        sortedInsert(stack, element);
        
        // Put back the removed element
        stack.push(temp);
    }
    
    // Sort in descending order (largest at top)
    public static void sortStackDescending(Stack<Integer> stack) {
        if (!stack.isEmpty()) {
            int temp = stack.pop();
            sortStackDescending(stack);
            sortedInsertDescending(stack, temp);
        }
    }
    
    private static void sortedInsertDescending(Stack<Integer> stack, int element) {
        if (stack.isEmpty() || element < stack.peek()) {
            stack.push(element);
            return;
        }
        
        int temp = stack.pop();
        sortedInsertDescending(stack, element);
        stack.push(temp);
    }
    
    // Sort using auxiliary stack (iterative approach)
    public static Stack<Integer> sortUsingAuxStack(Stack<Integer> input) {
        Stack<Integer> auxStack = new Stack<>();
        
        while (!input.isEmpty()) {
            int temp = input.pop();
            
            // Move elements from aux stack back to input
            // until correct position is found
            while (!auxStack.isEmpty() && auxStack.peek() > temp) {
                input.push(auxStack.pop());
            }
            
            auxStack.push(temp);
        }
        
        return auxStack;
    }
    
    public static void main(String[] args) {
        System.out.println("=== STACK SORTING DEMO ===\n");
        
        // Test 1: Recursive sort (ascending)
        Stack<Integer> stack1 = new Stack<>();
        stack1.push(30);
        stack1.push(10);
        stack1.push(50);
        stack1.push(20);
        stack1.push(40);
        
        System.out.println("Original stack: " + stack1);
        sortStack(stack1);
        System.out.println("Sorted (ascending): " + stack1);
        System.out.println("Top element: " + stack1.peek());
        
        System.out.println("\n" + "=".repeat(40) + "\n");
        
        // Test 2: Descending sort
        Stack<Integer> stack2 = new Stack<>();
        stack2.push(30);
        stack2.push(10);
        stack2.push(50);
        stack2.push(20);
        
        System.out.println("Original stack: " + stack2);
        sortStackDescending(stack2);
        System.out.println("Sorted (descending): " + stack2);
        System.out.println("Top element: " + stack2.peek());
        
        System.out.println("\n" + "=".repeat(40) + "\n");
        
        // Test 3: Using auxiliary stack
        Stack<Integer> stack3 = new Stack<>();
        stack3.push(25);
        stack3.push(5);
        stack3.push(15);
        stack3.push(35);
        stack3.push(10);
        
        System.out.println("Original stack: " + stack3);
        Stack<Integer> sorted = sortUsingAuxStack(stack3);
        System.out.println("Sorted using aux stack: " + sorted);
        System.out.println("Input stack after sorting: " + stack3);
    }
}