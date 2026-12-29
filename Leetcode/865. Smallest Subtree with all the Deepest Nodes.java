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
    
    public TreeNode subtreeWithAllDeepest(TreeNode root) {  

        if(root==null){
            return null;
        }      
        ArrayList<ArrayList<TreeNode>>res = new ArrayList<>();
        ArrayDeque<TreeNode>stack = new ArrayDeque<>();
        stack.offer(root);
        int size = 1;
        while(!stack.isEmpty()){
            ArrayList<TreeNode>temp = new ArrayList<>();
            for(int i=0;i<size;i++){                
                TreeNode q = stack.poll();
                temp.add(q);

                if(q.right!=null){
                    stack.offer(q.right);
                }
                if(q.left!=null){
                    stack.offer(q.left);
                }
                
            }
            res.add(temp);
            size = stack.size();
        }

        int sz = res.size();
        if(res.size()==0){
            return null;
        }
        ArrayList<TreeNode>temp = res.get(sz-1);
        int st = temp.size();
        if(st==1){
            return temp.get(0);
        }
        else{
            TreeNode ans = temp.get(0);
            // for(int i = 1; i < temp.size(); i++) {
            //     ans = LCA(root, ans, temp.get(i));                
            // }
            
            TreeNode ans2 = temp.get(st-1);
            return LCA(root,ans,ans2);
        }


    }

    public TreeNode LCA(TreeNode root,TreeNode p,TreeNode q){
        if(root==null){
            return null;
        }        

        if(p == root || q == root){
            
            return root;
        }

        TreeNode left = LCA(root.left,p,q);
        TreeNode right = LCA(root.right,p,q);

        if(left!=null && right!=null){
            return root;
        }
        return left==null?right:left;
    }
}