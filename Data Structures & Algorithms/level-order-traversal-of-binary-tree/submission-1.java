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
    List<List<Integer>> res;
    public List<List<Integer>> levelOrder(TreeNode root) {
        res = new ArrayList<>();
        bfs(root);
        return res;
    }

    private void bfs(TreeNode node) {
        Queue<TreeNode> q = new LinkedList<>(); // FIFO
        q.offer(node);

        while (!q.isEmpty()) {
            List<Integer> level = new ArrayList<>();

            for (int i = q.size(); i > 0; i--) {
                TreeNode cur = q.poll();
                if (cur != null) {
                    level.add(cur.val);
                    q.offer(cur.left);
                    q.offer(cur.right);
                }
            }

            if (level.size() > 0) {
                res.add(level);
            }

        }

    }
}
