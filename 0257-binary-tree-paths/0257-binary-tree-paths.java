class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> path = new ArrayList<>();

        printToLeaf(root , "" , path);
        return path;
    }

    public void printToLeaf(TreeNode root , String ans , List<String> path){
        if(root == null){
            return;
        }

        ans += root.val;

        // Check if current node is leaf
        if(root.left == null && root.right == null){
            path.add(ans);
            return;
        }

        ans += "->";

        printToLeaf(root.left , ans , path);
        printToLeaf(root.right , ans , path);
    }
}