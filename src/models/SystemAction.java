package models;

// I created this class to store actions in the Stack.
// This allows me to implement the "Undo" feature by popping the last action.
public class SystemAction {
    private String operationType; // e.g., "ADD_PATIENT", "REGISTER_DOCTOR"
    private Object relatedObject; // The object that was added/changed

    public SystemAction(String operationType, Object relatedObject) {
        this.operationType = operationType;
        this.relatedObject = relatedObject;
    }

    public String getOperationType() { return operationType; }
    public Object getRelatedObject() { return relatedObject; }
}