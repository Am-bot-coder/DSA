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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        
        TreeNode sub = findNode(root,subRoot);
        if(sub==null){
            return false;
        }
        else{
            return true;
        }        
    }

    public TreeNode findNode(TreeNode root,TreeNode subRoot){
        boolean flag = false;
        if(root == null){
            return null;
        }

        if(root.val == subRoot.val){
            flag = match(root,subRoot);            
        }
        if(flag==true){
            return root;
        }

        TreeNode l = findNode(root.left,subRoot);
        TreeNode r = findNode(root.right,subRoot);

        if(l!=null){
            return l;
        }
        if(r!=null){
            return r;
        }
        else{
            return null;
        }


    }

    public boolean match(TreeNode t1,TreeNode t2){
        
        if(t1==null && t2==null){
            return true;
        }
        else if(t1==null && t2!=null){
            return false;
        }
        else if(t1!=null && t2==null){
            return false;
        }
        
        return (t1.val==t2.val && match(t1.left,t2.left) && match(t1.right,t2.right));
    }
}