class Solution {

    public TreeNode deleteNode(TreeNode root, int key) {

        if (root == null) {
            return null;
        }

        // If the root itself is the node to delete
        if (root.val == key) {
            return helper(root);
        }

        TreeNode dummy = root;

        while (root != null) {

            if (root.val > key) {

                if (root.left != null && root.left.val == key) {
                    root.left = helper(root.left);
                    break;
                } 
                else {
                    root = root.left;
                }

            } 
            else {

                if (root.right != null && root.right.val == key) {
                    root.right = helper(root.right);
                    break;
                } 
                else {
                    root = root.right;
                }
            }
        }

        return dummy;
    }

    // Handles deletion of a node
    public TreeNode helper(TreeNode root) {

        // Case 1: No left child
        if (root.left == null) {
            return root.right;
        }

        // Case 2: No right child
        else if (root.right == null) {
            return root.left;
        }

        // Case 3: Both children exist
        TreeNode rightChild = root.right;

        TreeNode lastRight = findLastRight(root.left);

        lastRight.right = rightChild;

        return root.left;
    }

    // Find rightmost node
    public TreeNode findLastRight(TreeNode root) {

        if (root.right == null) {
            return root;
        }

        return findLastRight(root.right);
    }
}