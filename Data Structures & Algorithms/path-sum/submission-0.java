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
    public boolean hasPathSum(TreeNode root, int target) {
        return doesSumExist(root, target, 0);
    }
    
    boolean doesSumExist(TreeNode node, int targetSum, int pathSum) {
        if (node == null) return false;
        pathSum += node.val;
        if (node.left == null && node.right == null) {
            if (pathSum == targetSum) return true;
            return false;
        } 
        return doesSumExist(node.left, targetSum, pathSum) || doesSumExist(node.right, targetSum, pathSum);
    }
}