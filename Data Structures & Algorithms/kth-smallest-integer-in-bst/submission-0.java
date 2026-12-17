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

    int count = 0;
    Integer answer = null;
    public int kthSmallest(TreeNode root, int k) {
        dfs(root, k);
        return answer;
    }

    void dfs(TreeNode node, int k) {
        if (node == null || answer != null) {
            return;
        }
        dfs(node.left, k);
        count++;
        if (count == k) {
            this.answer = node.val;
            return;
        }
        dfs(node.right, k);
    }
}
