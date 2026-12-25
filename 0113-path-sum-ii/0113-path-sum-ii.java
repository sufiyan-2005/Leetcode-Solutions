
class Solution {

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> allAns = new ArrayList<>(); 
        List<Integer> ans = new ArrayList<>();

        helper(root , targetSum , ans , allAns);
        return allAns;
    }

    public void helper(TreeNode root, int targetSum , List<Integer> ans, List<List<Integer>> allAns){
        if(root == null){
            return;
        }

        ans.add(root.val);

        if(root.left == null && root.right == null){
            if(root.val == targetSum){
                allAns.add(new ArrayList<>(ans));
                
            }
            ans.remove(ans.size()-1);
            return;
        }

        helper(root.left , targetSum - root.val , ans , allAns);
        helper(root.right , targetSum - root.val , ans , allAns);

        ans.remove(ans.size()-1);
        return;
    }
}