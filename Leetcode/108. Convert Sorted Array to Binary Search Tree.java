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
    public TreeNode sortedArrayToBST(int[] nums) {

        if(nums.length==0){
            return null;
        }
        int n = nums.length;
        int idx = n/2;
        TreeNode root = new TreeNode(nums[idx]);
        TreeNode trav = root;
        if(idx-1>=0){
            
            int L[] = Arrays.stream(nums,0,idx).toArray(); 
            trav.left = sortedArrayToBST(L);
        }
        if(idx+1<n){
            int R[] = Arrays.stream(nums,idx+1,n).toArray();
            trav.right = sortedArrayToBST(R);
        }

        

        return root;
    }
    

    
}