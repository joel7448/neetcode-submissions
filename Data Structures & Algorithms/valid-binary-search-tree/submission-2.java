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
    boolean firstElement = true;
    TreeNode prevNode = new TreeNode(Integer.MIN_VALUE);
    boolean ans = true;
    public void helper(TreeNode root)
    {
        isValidBST(root.left);

        if(firstElement == true)
        {
            firstElement = false;
        }
        if(firstElement == false && prevNode.val >= root.val)
        {
            ans = false;
            return;
         }
        prevNode = root;
        isValidBST(root.right);
       
    }
    public boolean isValidBST(TreeNode root) {
        if(root == null) return true;
        helper(root);
        return ans;       
    }
}
