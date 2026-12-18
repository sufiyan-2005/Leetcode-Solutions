class Solution {
    public int countNodes(TreeNode root) {
        if(root == null){
            return 0;
        }

        int leftHeight = leftDepth(root);
        int rightHeight = rightDepth(root);

        if (leftHeight == rightHeight) {
            return (1 << leftHeight) - 1;
        }

        int totalCount = countNodes(root.left) + countNodes(root.right) + 1;
        return totalCount;
    }


    //calculating Left subtree height
    public int leftDepth(TreeNode root){
        if(root == null){
            return 0;
        }

        return 1 + leftDepth(root.left);
    }


    //calculating Right subtree height
    public int rightDepth(TreeNode root){
        if(root == null){
            return 0;
        }

        return 1 + rightDepth(root.right);
    }
}