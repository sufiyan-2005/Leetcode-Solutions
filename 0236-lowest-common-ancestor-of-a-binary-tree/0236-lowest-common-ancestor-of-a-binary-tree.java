class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        //optimal soln -> time : O(N) and Space : O(N)

        //base case
        if(root == null){
            return null;
        }

        // in this case the LCA is root , so return root
        if(root.val == p.val || root.val == q.val){
            return root;
        }

        TreeNode leftLca = lowestCommonAncestor(root.left , p , q);
        TreeNode rightLca = lowestCommonAncestor(root.right , p , q);

        // case 1: rightSubtree = null hai OR left mein val hai
        if(rightLca == null){
            return leftLca;
        }

        // case 2: leftSubtree = null hai OR right mein val hai
        if(leftLca == null){
            return rightLca;
        }

        return root;
    }
}