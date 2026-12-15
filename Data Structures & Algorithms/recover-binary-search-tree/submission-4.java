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
    TreeNode prev = null;  
    TreeNode firstElement = null;
    TreeNode secondElement = null;
    public void swap(TreeNode curr, TreeNode prev)
    {
        int temp = curr.val;
        curr.val = prev.val;
        prev.val = temp;

    }
    public void traversal (TreeNode root)
    {
        if(root == null) return ;
        traversal(root.left);
        if(prev != null && prev.val >= root.val)   
        {
            if(firstElement == null)
            {
                firstElement = prev;
            }
          
            secondElement = root;
            
           
            
        }
       
        prev = root;
        traversal(root.right);
       

    }
    public void recoverTree(TreeNode root) {
        if(root == null) return ;
        traversal(root);
        swap(firstElement, secondElement);
        
    }
}