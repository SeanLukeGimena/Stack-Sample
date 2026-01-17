// ========================================
// FILE: UndoRedoStack.java
// Stack for Undo/Redo Operations
// ========================================

import java.util.Stack;

public class UndoRedoStack {
    private Stack<String> undoStack;
    private Stack<String> redoStack;
    
    public UndoRedoStack() {
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }
    
    // Perform an action (e.g., user input)
    public void performAction(String action) {
        undoStack.push(action);
        redoStack.clear(); // Clear redo stack when new action is performed
        System.out.println("Action performed: " + action);
    }
    
    // Undo last action
    public String undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo!");
            return null;
        }
        String action = undoStack.pop();
        redoStack.push(action);
        System.out.println("Undone: " + action);
        return action;
    }
    
    // Redo last undone action
    public String redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Nothing to redo!");
            return null;
        }
        String action = redoStack.pop();
        undoStack.push(action);
        System.out.println("Redone: " + action);
        return action;
    }
    
    public void showCurrentState() {
        System.out.println("Current actions: " + undoStack);
    }
    
    public static void main(String[] args) {
        System.out.println("=== UNDO/REDO OPERATIONS DEMO ===\n");
        
        UndoRedoStack editor = new UndoRedoStack();
        
        editor.performAction("Type 'Hello'");
        editor.performAction("Type 'World'");
        editor.performAction("Delete 'World'");
        editor.performAction("Type 'Java'");
        
        System.out.println();
        editor.showCurrentState();
        
        System.out.println();
        editor.undo();
        editor.undo();
        
        System.out.println();
        editor.showCurrentState();
        
        System.out.println();
        editor.redo();
        
        System.out.println();
        editor.showCurrentState();
    }
}