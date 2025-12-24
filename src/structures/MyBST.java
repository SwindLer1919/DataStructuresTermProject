package structures;

// My custom Binary Search Tree implementation.
// I use this for efficient searching (e.g., finding a patient by Name).
// It keeps data sorted, allowing for O(log n) search time on average.
public class MyBST<T extends Comparable<T>> {

    // Internal class specifically for the Tree structure
    private class TreeNode {
        T data;
        TreeNode left;
        TreeNode right;

        TreeNode(T data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    private TreeNode root;

    public MyBST() {
        this.root = null;
    }

    // Inserts a new item into the correct position in the tree
    public void insert(T data) {
        root = insertRec(root, data);
    }

    // Recursive helper for insertion
    private TreeNode insertRec(TreeNode root, T data) {
        if (root == null) {
            return new TreeNode(data);
        }

        // Decide to go left or right
        if (data.compareTo(root.data) < 0) {
            root.left = insertRec(root.left, data);
        } else if (data.compareTo(root.data) > 0) {
            root.right = insertRec(root.right, data);
        }
        // If equal, we usually don't insert duplicates in strict BST, or we can handle it.
        // For simplicity, I ignore duplicates here.

        return root;
    }

    // Searches for a specific item
    public boolean search(T data) {
        return searchRec(root, data);
    }

    private boolean searchRec(TreeNode root, T data) {
        if (root == null) {
            return false;
        }
        if (data.equals(root.data)) {
            return true;
        }
        // Go left or right based on comparison
        return data.compareTo(root.data) < 0
                ? searchRec(root.left, data)
                : searchRec(root.right, data);
    }

    // In-Order traversal (Left-Root-Right)
    // Useful for printing the list in alphabetical order
    public void printInOrder() {
        inOrderRec(root);
        System.out.println();
    }

    private void inOrderRec(TreeNode root) {
        if (root != null) {
            inOrderRec(root.left);
            System.out.print(root.data + " ");
            inOrderRec(root.right);
        }
    }
}