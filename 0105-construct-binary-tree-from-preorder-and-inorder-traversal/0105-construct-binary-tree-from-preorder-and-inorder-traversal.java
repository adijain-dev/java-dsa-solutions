class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int value) {
        val = value;
    }
}

class Solution {
    private int preIndex;

    // Builds the tree using the current inorder range.
    private TreeNode build(
        int[] preorder,
        int[] inorder,
        int inStart,
        int inEnd
    ) {
        if (inStart > inEnd) {
            return null;
        }

        // preorder[preIndex] is the root
        // of the current subtree.
        int rootValue = preorder[preIndex++];
        TreeNode root = new TreeNode(rootValue);

        int rootIndex = inStart;

        // The root position splits inorder
        // into left and right subtree ranges.
        while (
            rootIndex <= inEnd &&
            inorder[rootIndex] != rootValue
        ) {
            rootIndex++;
        }

        root.left = build(
            preorder,
            inorder,
            inStart,
            rootIndex - 1
        );

        root.right = build(
            preorder,
            inorder,
            rootIndex + 1,
            inEnd
        );

        return root;
    }

    // Reconstructs the binary tree from
    // preorder and inorder traversals.
    public TreeNode buildTree(
        int[] preorder,
        int[] inorder
    ) {
        preIndex = 0;

        return build(
            preorder,
            inorder,
            0,
            inorder.length - 1
        );
    }
}

public class Main {
    public static void main(String[] args) {
        int[] preorder = {
            3, 9, 20, 15, 7
        };

        int[] inorder = {
            9, 3, 15, 20, 7
        };

        Solution solution = new Solution();

        TreeNode root =
            solution.buildTree(
                preorder,
                inorder
            );
    }
}