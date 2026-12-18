class Solution {
    static int sumBT(Node root) {
        //BASE CASE
        if(root == null){
            return 0;
        }
        
        int leftTreeSum = sumBT(root.left);
        int rightTreeSum = sumBT(root.right);
        
        int totalSum = leftTreeSum + rightTreeSum + root.data;
        return totalSum;
    }
}
