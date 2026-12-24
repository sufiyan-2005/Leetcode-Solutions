
class Solution {
    public void toSumTree(Node root) {
        transform(root);
    }
    
    public int transform(Node root){
        if(root == null){
            return 0;
        }
        
        int oldVal = root.data;
        
        int leftSum = transform(root.left);
        int rightSum = transform(root.right);
        
        root.data = leftSum + rightSum;
        
        return oldVal + leftSum + rightSum;
    }
}
