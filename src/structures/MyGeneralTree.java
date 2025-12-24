package structures;

import java.util.ArrayList;
import java.util.List;

// My custom General Tree implementation.
// Unlike BST, a node here can have multiple children.
// I use this to model the hierarchy: Hospital -> Departments -> Doctors.

public class MyGeneralTree<T> {

    // Internal node class for General Tree
    private class GNode {
        T data;
        List<GNode> children;

        GNode(T data) {
            this.data = data;
            this.children = new ArrayList<>();
        }
    }

    private GNode root;

    public MyGeneralTree(T rootData) {
        this.root = new GNode(rootData);
    }

    // Adds a child to a specific parent node
    // First, I have to find the parent, then add the child to its list.
    public void addChild(T parentData, T childData) {
        GNode parentNode = findNode(root, parentData);
        if (parentNode != null) {
            parentNode.children.add(new GNode(childData));
        } else {
            System.out.println("Parent not found: " + parentData);
        }
    }

    // Helper method to find a node in the tree (using recursion)
    private GNode findNode(GNode node, T data) {
        if (node == null) return null;
        if (node.data.equals(data)) return node;

        for (GNode child : node.children) {
            GNode found = findNode(child, data);
            if (found != null) return found;
        }
        return null;
    }

    // Prints the hierarchy (simple indentation for visualization)
    public void printTree() {
        printTreeRec(root, 0);
    }

    private void printTreeRec(GNode node, int level) {
        if (node == null) return;

        // Print indentation based on depth level
        for (int i = 0; i < level; i++) {
            System.out.print("  ");
        }
        System.out.println("- " + node.data);

        for (GNode child : node.children) {
            printTreeRec(child, level + 1);
        }
    }
}