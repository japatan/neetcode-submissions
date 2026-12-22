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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;

        Deque<TreeNode> stack = new ArrayDeque<>();
        Deque<Integer> depths = new ArrayDeque<>();
        stack.push(root);
        depths.push(0);

        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            int depth = depths.pop();

            if (depth == res.size()) res.add(node.val); // first at this depth

            if (node.left != null) {
                stack.push(node.left);
                depths.push(depth + 1);
            }
            if (node.right != null) {
                stack.push(node.right);
                depths.push(depth + 1);
            }
        }
        return res;        
    }
}
