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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if(preorder.length == 0){
            return null;
        }
        
        TreeNode root =  new TreeNode(preorder[0]);

        int leftArr[] = Arrays.stream(inorder).takeWhile(e->e!=preorder[0]).toArray();
        int x = leftArr.length;

        int rightArr[] = Arrays.stream(inorder).skip(x+1).toArray();

        int preLeft[] = Arrays.stream(preorder).skip(1).limit(x).toArray();
        int preRight[] =Arrays.stream(preorder).skip(x+1).toArray(); 


        root.left = buildTree(preLeft,leftArr);
        root.right = buildTree(preRight,rightArr);
        

        return root;
    }
}