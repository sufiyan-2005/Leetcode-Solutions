class Solution {
    int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return diameter;
    }

    public int height(TreeNode root) {
        if(root == null){
            return 0;
        }

        int leftPath = height(root.left);
        int rightPath =  height(root.right);

        diameter = Math.max(diameter , leftPath + rightPath);
        
        // self diameter
        //Ye current node ki height return karega, taaki parent node apni height calculate kar sake
        // -> Math.max(leftPath , rightPath) + 1
        return Math.max(leftPath , rightPath) + 1;  
    }
}