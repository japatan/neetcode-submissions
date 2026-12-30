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
    int res;

    public int goodNodes(TreeNode root) {
        if (root == null) return 0;
        int rootVal = root.val;
        res = 0;
        dfs(root, rootVal);
        return res;
    }

    private void dfs(TreeNode node, int rootVal) {
        if (node == null) return;
        rootVal = Math.max(rootVal, node.val);
        if (node.val >= rootVal) {
            res++;
        }
        dfs(node.left, rootVal);
        dfs(node.right, rootVal);
    }
}
