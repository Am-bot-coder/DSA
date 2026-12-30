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
    int sum = 0;
    public int sumNumbers(TreeNode root) {
        rec(root,0);
        return sum;
    }
    public boolean isleaf(TreeNode root){
        if(root.left==null && root.right == null){
            return true;
        }
        return false;

    }

    public void rec(TreeNode root,int v) {
        int temp = v;
        if(isleaf(root)){
            temp = temp * 10 + root.val;
            sum+=temp;
            return;
        }
        
        temp = temp * 10 + root.val;
        if(root.left!=null){
            rec(root.left,temp);
        }
        if(root.right!=null){
            rec(root.right,temp);
        }

    }
}