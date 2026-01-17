// ========================================
// FILE: StackMerge.java
// Merge Operations for Stacks
// ========================================

import java.util.Stack;

public class StackMerge {
    
    // Merge two stacks into a third stack (preserves order)
    public static Stack<Integer> mergeStacks(Stack<Integer> stack1, Stack<Integer> stack2) {
        Stack<Integer> result = new Stack<>();
        Stack<Integer> temp = new Stack<>();
        
        // Copy stack1 to temp (reverses order)
        while (!stack1.isEmpty()) {
            temp.push(stack1.pop());
        }
        
        // Copy temp to result (restores original order)
        while (!temp.isEmpty()) {
            result.push(temp.pop());
        }
        
        // Copy stack2 to temp
        while (!stack2.isEmpty()) {
            temp.push(stack2.pop());
        }
        
        // Copy temp to result
        while (!temp.isEmpty()) {
            result.push(temp.pop());
        }
        
        return result;
    }
    
    // Merge without destroying original stacks
    public static Stack<Integer> mergeNonDestructive(Stack<Integer> stack1, Stack<Integer> stack2) {
        Stack<Integer> result = new Stack<>();
        Stack<Integer> temp1 = new Stack<>();
        Stack<Integer> temp2 = new Stack<>();
        
        // Copy stack1 to temp1 and result
        for (Integer num : stack1) {
            result.push(num);
        }
        
        // Copy stack2 to result
        for (Integer num : stack2) {
            result.push(num);
        }
        
        return result;
    }
    
    // Merge and sort the result
    public static Stack<Integer> mergeAndSort(Stack<Integer> stack1, Stack<Integer> stack2) {
        Stack<Integer> merged = mergeStacks(stack1, stack2);
        
        // Use StackSort if available, or implement inline
        Stack<Integer> sorted = new Stack<>();
        
        while (!merged.isEmpty()) {
            int temp = merged.pop();
            
            while (!sorted.isEmpty() && sorted.peek() > temp) {
                merged.push(sorted.pop());
            }
            
            sorted.push(temp);
        }
        
        return sorted;
    }
    
    // Interleave two stacks
    public static Stack<Integer> interleaveStacks(Stack<Integer> stack1, Stack<Integer> stack2) {
        Stack<Integer> result = new Stack<>();
        Stack<Integer> temp1 = new Stack<>();
        Stack<Integer> temp2 = new Stack<>();
        
        // Reverse both stacks to process from bottom
        while (!stack1.isEmpty()) {
            temp1.push(stack1.pop());
        }
        while (!stack2.isEmpty()) {
            temp2.push(stack2.pop());
        }
        
        // Interleave elements
        while (!temp1.isEmpty() || !temp2.isEmpty()) {
            if (!temp1.isEmpty()) {
                result.push(temp1.pop());
            }
            if (!temp2.isEmpty()) {
                result.push(temp2.pop());
            }
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        System.out.println("=== STACK MERGE DEMO ===\n");
        
        // Test 1: Basic merge
        Stack<Integer> stack1 = new Stack<>();
        stack1.push(1);
        stack1.push(2);
        stack1.push(3);
        
        Stack<Integer> stack2 = new Stack<>();
        stack2.push(4);
        stack2.push(5);
        stack2.push(6);
        
        System.out.println("Stack 1: " + stack1);
        System.out.println("Stack 2: " + stack2);
        
        Stack<Integer> merged = mergeStacks(
            (Stack<Integer>) stack1.clone(), 
            (Stack<Integer>) stack2.clone()
        );
        System.out.println("Merged: " + merged);
        
        System.out.println("\n" + "=".repeat(40) + "\n");
        
        // Test 2: Non-destructive merge
        Stack<Integer> stack3 = new Stack<>();
        stack3.push(10);
        stack3.push(20);
        
        Stack<Integer> stack4 = new Stack<>();
        stack4.push(30);
        stack4.push(40);
        
        System.out.println("Stack 3: " + stack3);
        System.out.println("Stack 4: " + stack4);
        
        Stack<Integer> merged2 = mergeNonDestructive(stack3, stack4);
        System.out.println("Merged (non-destructive): " + merged2);
        System.out.println("Stack 3 after merge: " + stack3);
        System.out.println("Stack 4 after merge: " + stack4);
        
        System.out.println("\n" + "=".repeat(40) + "\n");
        
        // Test 3: Interleave
        Stack<Integer> stack5 = new Stack<>();
        stack5.push(1);
        stack5.push(3);
        stack5.push(5);
        
        Stack<Integer> stack6 = new Stack<>();
        stack6.push(2);
        stack6.push(4);
        stack6.push(6);
        
        System.out.println("Stack 5: " + stack5);
        System.out.println("Stack 6: " + stack6);
        
        Stack<Integer> interleaved = interleaveStacks(
            (Stack<Integer>) stack5.clone(), 
            (Stack<Integer>) stack6.clone()
        );
        System.out.println("Interleaved: " + interleaved);
    }
}