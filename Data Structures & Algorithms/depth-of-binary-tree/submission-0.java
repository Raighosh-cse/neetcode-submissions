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
    public static int depth(TreeNode root,int count){
        if(root==null) return count;
        count++;
        int a = depth(root.left,count);
        int b = depth(root.right,count);
        return Math.max(a,b);

    }
    public int maxDepth(TreeNode root) {
        int count = 0; 
        int maxdepth = depth(root,count);
        return maxdepth;
       
    }
}