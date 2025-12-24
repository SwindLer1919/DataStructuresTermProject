package managers;

import models.SystemAction;
import structures.MyStack;

public class UndoManager {
    private MyStack<SystemAction> actionStack;

    public UndoManager() {
        this.actionStack = new MyStack<>();
    }

    public void addAction(String type, Object relatedObject) {
        SystemAction action = new SystemAction(type, relatedObject);
        actionStack.push(action);
    }

    public void undoLastAction() {
        if (actionStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }

        SystemAction lastAction = actionStack.pop();
        System.out.println("Undoing action: " + lastAction.getOperationType());

        // Logic to reverse the action would go here
        // For this project, printing it might be enough to show usage of Stack
    }
}