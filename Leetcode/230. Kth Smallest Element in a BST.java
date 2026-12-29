class Solution {
    public int kthSmallest(TreeNode root, int k) {

        ArrayDeque<TreeNode>stack = new ArrayDeque<>();
        TreeNode trav = root;
        int count=0;
        
        if(root==null){
            return -1;
        }
        while(!stack.isEmpty() || trav!=null){
            while(trav!=null){
                stack.push(trav);
                trav = trav.left;
            }
            trav = stack.pop();
            count++;
            if(count==k){
                return trav.val;
            }
            trav = trav.right;
        }

        return trav.val;
        
    }
}