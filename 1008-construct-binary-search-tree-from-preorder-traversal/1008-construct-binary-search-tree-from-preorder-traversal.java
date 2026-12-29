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

        if(val <= min || val >= max){
            return null;
        }
        
        // if not null then create new node
        TreeNode newNode = new TreeNode(preorder[idx]);
        idx++;

        // creating left subtree
        newNode.left = buildTree(preorder , min , val);

        // creating right subtree
        newNode.right = buildTree(preorder , val , max);

        return newNode;
    }
}