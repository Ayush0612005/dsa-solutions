/*
 * LeetCode 100 - Same Tree
 * Difficulty: Easy
 *
 * Approach:
 * Use recursion (Depth-First Search).
 *
 * 1. If both nodes are null, return true.
 * 2. If only one node is null, return false.
 * 3. If their values differ, return false.
 * 4. Recursively compare their left and right subtrees.
 * 5. Both subtrees must be identical.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(h)
 *                  h = height of the tree (recursion stack)
 */

class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {

        if (p == null && q == null) {
            return true;
        }

        if (p == null || q == null) {
            return false;
        }

        if (p.val != q.val) {
            return false;
        }

        return isSameTree(p.left, q.left) &&
               isSameTree(p.right, q.right);
    }
}
