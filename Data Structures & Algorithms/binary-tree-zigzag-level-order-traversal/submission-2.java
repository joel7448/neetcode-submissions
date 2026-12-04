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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        List<List<Integer>> res = new ArrayList<>();
        boolean direction = true;
        if(root == null) return res;
        q.add(root);
        while(!q.isEmpty())
        {
            List<Integer> level = new ArrayList<>();
            int size = q.size();

            for(int i = 0; i < size ; i++)
            {
                TreeNode curr = q.poll();
                level.add(curr.val);
                if(curr.left != null)
                {
                   q.add(curr.left);
                }

                if(curr.right != null)
                {
                   q.add(curr.right);
                }


            }
            if(direction)
            {
                res.add(level);
            }
            else{
                Collections.reverse(level);
                res.add(level);
            }
            direction = !direction;

        }
        return res;
    }
}