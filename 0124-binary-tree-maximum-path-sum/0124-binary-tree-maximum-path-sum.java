class Solution {

    int ans = Integer.MIN_VALUE;

    public int helper(TreeNode root){
        if(root == null){
            return 0;
        }

        int left = Math.max(0 , helper(root.left));
        int right = Math.max(0 , helper(root.right));

        ans = Math.max(ans , root.val + left + right);

        //we want to return single path going above
        return root.val + Math.max(left , right);
    }

    public int maxPathSum(TreeNode root) {
        helper(root);
        return ans;
    }
}