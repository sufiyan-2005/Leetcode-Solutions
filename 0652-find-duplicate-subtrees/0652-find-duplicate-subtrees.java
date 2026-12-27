class Solution {

    public String helper(TreeNode root , HashMap<String , Integer> map , List<TreeNode> ans){
        if(root == null){
            return "?";
        }

        String left = helper(root.left , map , ans);
        String right = helper(root.right , map , ans);

       String pattern = Integer.toString( root.val ) + "#" + left + "#" + right + "#";

        if(map.containsKey(pattern) == false){
            map.put(pattern , 1);
        }else{
            if(map.get(pattern) == 1){
                ans.add(root);
            }
            map.put(pattern , map.get(pattern) + 1);
        }
        return pattern;
    }

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) { // # => difference , ? => null
       HashMap<String , Integer> map = new HashMap<>();
       List<TreeNode> ans = new ArrayList<>();

       helper(root , map , ans);
       return ans;
    } 
}