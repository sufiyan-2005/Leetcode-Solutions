class Solution {
    public int maxLevelSum(TreeNode root) {

    Queue<TreeNode> q = new LinkedList<>();

        int ans = 1;
        int level = 0;
        int maxSum = Integer.MIN_VALUE;;

        q.offer(root);

        while(!q.isEmpty()){

            int size = q.size();
            int currSum = 0;
            level++;

            for(int i=0; i<size; i++){
                TreeNode curr = q.poll();

                currSum += curr.val;

                // calculating left sum
                if(curr.left != null){
                    q.offer(curr.left);
                }

                // calculating Right sum
                if(curr.right != null){
                    q.offer(curr.right);
                }
            }
            if(currSum > maxSum){
                maxSum = currSum;
                ans = level;
            }
        }
        return ans;
    }
}