class Solution {

    int prev = -1;
    int ans = Integer.MAX_VALUE;

    public void inOrder(TreeNode root){
        if(root == null){
            return;
        }

        inOrder(root.left);

        if(prev != -1){
            ans = Math.min(ans , root.val - prev);
        }

        prev = root.val;

        inOrder(root.right);
    }

    public int minDiffInBST(TreeNode root) {
        inOrder(root);
        return ans;
    }
}