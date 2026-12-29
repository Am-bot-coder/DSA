
class Solution {
    public boolean flipEquiv(TreeNode root1, TreeNode root2) {

        
        if (root1 == null && root2 == null) {
            return true;
        }

        
        if (root1 == null || root2 == null) {
            return false;
        }

        // Step 3: Values must match
        if (root1.val != root2.val) {
            return false;
        }

        // Case 1: No flipping
        boolean noFlip =
            flipEquiv(root1.left, root2.left) &&
            flipEquiv(root1.right, root2.right);

        // Case 2: Flip left and right
        boolean flip =
            flipEquiv(root1.left, root2.right) &&
            flipEquiv(root1.right, root2.left);

        // Either possibility should work
        return noFlip || flip;
    }
}
