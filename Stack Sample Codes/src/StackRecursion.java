// ========================================
// FILE: StackRecursion.java
// Recursive Operations on Stack
// ========================================

import java.util.Stack;

public class StackRecursion {
    
    // Reverse stack using recursion
    public static void reverseStack(Stack<Integer> stack) {
        if (!stack.isEmpty()) {
            // Remove bottom element
            int bottom = popBottom(stack);
            
            // Reverse remaining stack
            reverseStack(stack);
            
            // Push bottom element on top
            stack.push(bottom);
        }
    }
    
    // Helper function to remove and return bottom element
    private static int popBottom(Stack<Integer> stack) {
        int top = stack.pop();
        
        if (stack.isEmpty()) {
            // This is the bottom element
            return top;
        }
        
        // Recursively get bottom element
        int bottom = popBottom(stack);
        
        // Push back the top element
        stack.push(top);
        
        return bottom;
    }
    
    // Insert element at bottom of stack using recursion
    public static void insertAtBottom(Stack<Integer> stack, int element) {
        if (stack.isEmpty()) {
            stack.push(element);
            return;
        }
        
        int top = stack.pop();
        insertAtBottom(stack, element);
        stack.push(top);
    }
    
    // Print stack using recursion
    public static void printStack(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return;
        }
        
        int top = stack.pop();
        printStack(stack);
        System.out.print(top + " ");
        stack.push(top);
    }
    
    // Calculate sum of all elements using recursion
    public static int sumStack(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return 0;
        }
        
        int top = stack.pop();
        int sum = top + sumStack(stack);
        stack.push(top);
        
        return sum;
    }
    
    // Find minimum element using recursion
    public static int findMin(Stack<Integer> stack) {
        if (stack.size() == 1) {
            int min = stack.peek();
            return min;
        }
        
        int top = stack.pop();
        int min = findMin(stack);
        stack.push(top);
        
        return Math.min(top, min);
    }
    
    // Count elements using recursion
    public static int countElements(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return 0;
        }
        
        int top = stack.pop();
        int count = 1 + countElements(stack);
        stack.push(top);
        
        return count;
    }
    
    // Delete middle element using recursion
    public static void deleteMiddle(Stack<Integer> stack) {
        int size = stack.size();
        deleteMiddleUtil(stack, 0, size / 2);
    }
    
    private static void deleteMiddleUtil(Stack<Integer> stack, int current, int middle) {
        if (stack.isEmpty() || current == middle) {
            if (!stack.isEmpty()) {
                stack.pop(); // Delete middle element
            }
            return;
        }
        
        int top = stack.pop();
        deleteMiddleUtil(stack, current + 1, middle);
        stack.push(top);
    }
    
    public static void main(String[] args) {
        System.out.println("=== STACK RECURSION DEMO ===\n");
        
        // Test 1: Reverse stack
        Stack<Integer> stack1 = new Stack<>();
        stack1.push(1);
        stack1.push(2);
        stack1.push(3);
        stack1.push(4);
        stack1.push(5);
        
        System.out.println("Original stack: " + stack1);
        reverseStack(stack1);
        System.out.println("Reversed stack: " + stack1);
        
        System.out.println("\n" + "=".repeat(40) + "\n");
        
        // Test 2: Insert at bottom
        Stack<Integer> stack2 = new Stack<>();
        stack2.push(5);
        stack2.push(4);
        stack2.push(3);
        
        System.out.println("Stack before insert: " + stack2);
        insertAtBottom(stack2, 99);
        System.out.println("After inserting 99 at bottom: " + stack2);
        
        System.out.println("\n" + "=".repeat(40) + "\n");
        
        // Test 3: Print using recursion
        Stack<Integer> stack3 = new Stack<>();
        stack3.push(10);
        stack3.push(20);
        stack3.push(30);
        stack3.push(40);
        
        System.out.print("Stack elements (recursive print): ");
        printStack(stack3);
        System.out.println();
        System.out.println("Stack after print: " + stack3);
        
        System.out.println("\n" + "=".repeat(40) + "\n");
        
        // Test 4: Sum of elements
        Stack<Integer> stack4 = new Stack<>();
        stack4.push(5);
        stack4.push(10);
        stack4.push(15);
        stack4.push(20);
        
        System.out.println("Stack: " + stack4);
        System.out.println("Sum of elements: " + sumStack(stack4));
        System.out.println("Stack after sum: " + stack4);
        
        System.out.println("\n" + "=".repeat(40) + "\n");
        
        // Test 5: Find minimum
        Stack<Integer> stack5 = new Stack<>();
        stack5.push(50);
        stack5.push(20);
        stack5.push(80);
        stack5.push(10);
        stack5.push(40);
        
        System.out.println("Stack: " + stack5);
        System.out.println("Minimum element: " + findMin(stack5));
        
        System.out.println("\n" + "=".repeat(40) + "\n");
        
        // Test 6: Delete middle
        Stack<Integer> stack6 = new Stack<>();
        stack6.push(1);
        stack6.push(2);
        stack6.push(3);
        stack6.push(4);
        stack6.push(5);
        
        System.out.println("Stack before: " + stack6);
        deleteMiddle(stack6);
        System.out.println("After deleting middle: " + stack6);
    }
}