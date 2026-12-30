class Solution {

    int res = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        if (root == null) {
            return 0;
        }

        res = Integer.MIN_VALUE;
        rec(root);

        return res;
    }

    public int rec(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int left = Math.max(0, rec(root.left));
        int right = Math.max(0, rec(root.right));

        
        int sum = root.val + left + right;

        res = Math.max(res, sum);

        
        return root.val + Math.max(left, right);
    }
}
