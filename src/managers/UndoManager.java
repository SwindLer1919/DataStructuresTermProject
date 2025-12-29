package managers;

import structures.MyStack;

public class UndoManager {
    // A history list that keeps track of executed operations
    private MyStack<String> actionHistory;

    public UndoManager() {
        // NO LONGER CAUSES AN ERROR: We removed the parameter because MyStack() works with a no-argument constructor.
        this.actionHistory = new MyStack<>();
    }

    public void addAction(String description) {
        actionHistory.push(description);
        System.out.println("Action Logged: " + description);
    }

    /**
     * Reverts the most recent operation.
     */

    public boolean undo() {
        if (actionHistory.isEmpty()) {
            return false;
        }

        String lastAction = actionHistory.pop();
        System.out.println("UNDO PERFORMED: " + lastAction);

        return true;
    }
}