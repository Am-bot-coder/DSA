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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n = postorder.length;
        if(postorder.length == 0){
            return null;
        }
        int inL[] = Arrays.stream(inorder).takeWhile(e->e!=postorder[n-1]).toArray();
        int x = inL.length;
        int inR[] =  Arrays.stream(inorder).skip(x+1).toArray();

        int postL[] = Arrays.stream(postorder).limit(x).toArray();
        int postR[] = Arrays.copyOfRange(postorder, x, postorder.length - 1);;

        TreeNode root =  new TreeNode(postorder[n-1]);
        root.left = buildTree(inL,postL);
        root.right = buildTree(inR,postR);       

        return root;
    }

    
}