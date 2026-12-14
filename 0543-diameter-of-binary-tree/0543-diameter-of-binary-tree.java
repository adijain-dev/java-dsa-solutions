class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int value) {
        val = value;
    }
}

class Solution {

    // Returns subtree height
    // measured in nodes.
    private int findHeight(TreeNode node) {
        // An empty subtree
        // has height zero.
        if (node == null) {
            return 0;
        }

        int leftHeight =
            findHeight(node.left);

        int rightHeight =
            findHeight(node.right);

        return 1 + Math.max(
            leftHeight,
            rightHeight
        );
    }

    // Checks every node as the
    // highest point of the diameter.
    private int findDiameter(TreeNode node) {
        // An empty subtree
        // has diameter zero.
        if (node == null) {
            return 0;
        }

        // Heights from both children form
        // the path through this node.
        int leftHeight =
            findHeight(node.left);

        int rightHeight =
            findHeight(node.right);

        int currentDiameter =
            leftHeight + rightHeight;

        // The longest path may lie
        // completely inside either subtree.
        int leftDiameter =
            findDiameter(node.left);

        int rightDiameter =
            findDiameter(node.right);

        return Math.max(
            currentDiameter,
            Math.max(
                leftDiameter,
                rightDiameter
            )
        );
    }

    // Returns the diameter
    // measured in edges.
    public int diameterOfBinaryTree(TreeNode root) {
        return findDiameter(root);
    }
}

public class Main {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        Solution solution = new Solution();

        System.out.println(
            solution.diameterOfBinaryTree(root)
        );
    }
}