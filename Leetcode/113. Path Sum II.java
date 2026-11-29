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
    List<List<Integer>>res = new ArrayList<>();
    
    
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        if(root==null){
            return res;
        }
        List<Integer>temp = new ArrayList<>();
        
        post(root,targetSum,temp);


        return res;

    }

    public void post(TreeNode root, int targetSum,List<Integer>temp){
        
        if(root==null){
            return;
        }
        List<Integer>temp2 = new ArrayList<>(temp);
        
        temp2.add(root.val);
        if(targetSum-root.val==0){
            if(root.left==null && root.right==null){
                res.add(temp2);
            }            
        }
        post(root.left,targetSum-root.val,temp2);
        post(root.right,targetSum-root.val,temp2);
        


    }
}