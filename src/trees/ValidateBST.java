package trees;

/**
 * Problem: Determine if a binary tree is a valid Binary Search Tree.
 * Approach: Recursive bounds checking - O(n) time, O(h) space (h = height).
 */
public class ValidateBST {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public static boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean validate(TreeNode node, long min, long max) {
        if (node == null) return true;
        if (node.val <= min || node.val >= max) return false;
        return validate(node.left, min, node.val) && validate(node.right, node.val, max);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(1);

        System.out.println("Is valid BST: " + isValidBST(root)); // true

        root.right.left = new TreeNode(4); // violates BST property
        System.out.println("Is valid BST: " + isValidBST(root)); // false
    }
}
