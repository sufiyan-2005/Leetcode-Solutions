class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {

        if(root == null){
            return null;
        }

        if(root.val < key){  // CASE 1 :=> searching in right subtree

            root.right = deleteNode(root.right , key);

        }else if(root.val > key){    // CASE 2 :=> searching in left subtree

            root.left = deleteNode(root.left , key);

        }else{                       // CASE 3 :=>  which have two children
        // case 1 :-> leaf node
            if(root.left == null && root.right == null){
                return null;
            }

        // case 2 signal child
            if(root.right == null){
                return root.left;
            }else if(root.left == null){
                return root.right;
            }

        // case 3 which have two children
        TreeNode inorderSuccessor =  findInorderSuccessor(root.right);
        root.val =  inorderSuccessor.val;
        root.right = deleteNode(root.right , inorderSuccessor.val);

        }
        return root;
    }

    public TreeNode findInorderSuccessor(TreeNode root){

        while(root.left != null){
            root = root.left;
        }
        return root;
    }
}