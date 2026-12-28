class Solution {    

    public boolean isSymmetric(TreeNode root) {
        if(root == null){
            return true;
        }

        return isMirror(root.left , root.right);
    }

    public boolean isMirror(TreeNode left , TreeNode right){

        if(left == null && right == null){
        return true;
     }

     if(left == null || right == null){
        return false;
     }

     //for left and right value 
     if (left.val != right.val) {
            return false;
        }

     boolean outer = isMirror(left.left , right.right);
     boolean inner = isMirror(left.right , right.left );

     return outer && inner;
    }
}