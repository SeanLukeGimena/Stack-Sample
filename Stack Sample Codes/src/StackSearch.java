// ========================================
// FILE: StackSearch.java
// Search Operations in Stack - O(n)
// ========================================

import java.util.Stack;

public class StackSearch {
    
    // Search for an element in stack (destructive - modifies stack)
    public static boolean searchDestructive(Stack<Integer> stack, int target) {
        System.out.println("Searching for " + target + " (destructive)...");
        
        while (!stack.isEmpty()) {
            int current = stack.pop();
            System.out.println("Checking: " + current);
            if (current == target) {
                System.out.println("Found " + target + "!");
                return true;
            }
        }
        System.out.println(target + " not found.");
        return false;
    }
    
    // Search for element (non-destructive - preserves stack)
    public static boolean searchNonDestructive(Stack<Integer> stack, int target) {
        System.out.println("Searching for " + target + " (non-destructive)...");
        
        Stack<Integer> temp = new Stack<>();
        boolean found = false;
        
        // Pop elements to temp stack while searching
        while (!stack.isEmpty()) {
            int current = stack.pop();
            temp.push(current);
            System.out.println("Checking: " + current);
            if (current == target) {
                found = true;
                System.out.println("Found " + target + "!");
            }
        }
        
        // Restore original stack
        while (!temp.isEmpty()) {
            stack.push(temp.pop());
        }
        
        if (!found) {
            System.out.println(target + " not found.");
        }
        
        return found;
    }
    
    // Search and return position (1-based from top)
    public static int searchPosition(Stack<Integer> stack, int target) {
        Stack<Integer> temp = new Stack<>();
        int position = -1;
        int count = 1;
        
        while (!stack.isEmpty()) {
            int current = stack.pop();
            temp.push(current);
            if (current == target && position == -1) {
                position = count;
            }
            count++;
        }
        
        // Restore original stack
        while (!temp.isEmpty()) {
            stack.push(temp.pop());
        }
        
        return position;
    }
    
    public static void main(String[] args) {
        System.out.println("=== STACK SEARCH DEMO ===\n");
        
        // Test non-destructive search
        Stack<Integer> stack1 = new Stack<>();
        stack1.push(5);
        stack1.push(10);
        stack1.push(15);
        stack1.push(20);
        stack1.push(25);
        
        System.out.println("Original stack: " + stack1);
        System.out.println();
        
        boolean found = searchNonDestructive(stack1, 15);
        System.out.println("Result: " + found);
        System.out.println("Stack after search: " + stack1);
        
        System.out.println("\n" + "=".repeat(40) + "\n");
        
        // Test destructive search
        Stack<Integer> stack2 = new Stack<>();
        stack2.push(5);
        stack2.push(10);
        stack2.push(15);
        
        System.out.println("Original stack: " + stack2);
        System.out.println();
        
        searchDestructive(stack2, 10);
        System.out.println("Stack after search: " + stack2);
        
        System.out.println("\n" + "=".repeat(40) + "\n");
        
        // Test position search
        Stack<Integer> stack3 = new Stack<>();
        stack3.push(100);
        stack3.push(200);
        stack3.push(300);
        stack3.push(400);
        
        System.out.println("Stack: " + stack3);
        int pos = searchPosition(stack3, 200);
        System.out.println("Position of 200 from top: " + pos);
        System.out.println("Stack after search: " + stack3);
    }
}