/*
 * LeetCode 104 - Maximum Depth of Binary Tree
 * Difficulty: Easy
 *
 * Approach:
 * Use recursion (Depth-First Search).
 *
 * 1. Base case: If the current node is null, return 0.
 * 2. Recursively calculate the depth of the left subtree.
 * 3. Recursively calculate the depth of the right subtree.
 * 4. Return the maximum of both depths + 1 for the current node.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(h)
 *                  h = height of the tree (recursion stack)
 */

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = maxDepth(root.left);
        int right = maxDepth(root.right);

        if (left > right) {
            return left + 1;
        } else {
            return right + 1;
        }
    }
}
