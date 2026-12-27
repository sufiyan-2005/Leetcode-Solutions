class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {

         // Both trees are empty
        if (p == null && q == null) {
            return true;
        }

        //one tree condtion
        if (p == null || q == null) {
            return false;
        }

        if(p.val != q.val){
            return false;
        }

        boolean left = isSameTree(p.left , q.left);
        boolean right = isSameTree(p.right , q.right);

    
        return left && right;
    }
}