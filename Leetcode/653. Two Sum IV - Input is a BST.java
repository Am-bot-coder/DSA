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
    public boolean findTarget(TreeNode root, int k) {
        HashMap<Integer,Integer>map = new HashMap<>();
        ArrayDeque<TreeNode>stack = new ArrayDeque<>();

        stack.push(root);
        while(!stack.isEmpty()){
            TreeNode temp = stack.pop();
            if(temp.left!=null){
                stack.push(temp.left);
            }
            if(temp.right!=null){
                stack.push(temp.right);
            }
            
            int v1 = temp.val;            
            Integer v2 = map.getOrDefault(v1,null);
            

            if(v2!=null){
                return true;
            }
            else{
                map.put(k-v1,v1);
            }

        }


        return false;
        
    }
}