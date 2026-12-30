class Solution {

    int idx = 0;

    public TreeNode bstFromPreorder(int[] preorder) {
        return buildTree(preorder , Integer.MIN_VALUE , Integer.MAX_VALUE);
    }

    public TreeNode buildTree(int[] preorder , int min , int max){
        if(idx >= preorder.length){
            return null;
        }

        int val = preorder[idx];

        if(val >= max || val <= min){
            return null;
        }


        TreeNode newNode = new TreeNode(val);
        idx++;

        newNode.left = buildTree(preorder , min , val);

        newNode.right = buildTree(preorder , val , max);

        return newNode;
    }
}