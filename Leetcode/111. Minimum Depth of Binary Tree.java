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
    public int minDepth(TreeNode root) {
        if(root==null){
            return 0;
        }
        int h = height(root);
        return h+1;
    }
    public int height(TreeNode N){
        if(N==null){
            return -1;
        }
        int l = height(N.left);
        int r = height(N.right);
        if(l==-1){
            return r+1;
        }
        if(r==-1){
            return l+1;
        }
        return Integer.min(l,r)+1;
    }
}