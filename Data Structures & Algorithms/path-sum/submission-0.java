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
    public boolean helper(TreeNode curr, int target, int sum )
    {
        if(curr == null) return false;
        sum+= curr.val;
        if(curr.left == null && curr.right == null)
        {
            return sum == target;
        }

        return helper(curr.left, target , sum) || helper(curr.right, target , sum);
    }

    public boolean hasPathSum(TreeNode root, int targetSum) {
       

        return helper(root, targetSum, 0);
    }
}