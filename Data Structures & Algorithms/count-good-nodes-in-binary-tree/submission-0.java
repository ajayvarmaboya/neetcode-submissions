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
    public int goodNodes(TreeNode root) {
        

        int maxNode=Integer.MIN_VALUE;

        return solve(root,maxNode);
    }
    public int solve(TreeNode root,int maxNode){
        if(root==null)return 0;

        int count=0;

        if(root.val>=maxNode){
            count=1;
        }

        maxNode=Math.max(maxNode,root.val);

        count+=solve(root.left,maxNode);
        count+=solve(root.right,maxNode);

        return count;
    }
}
