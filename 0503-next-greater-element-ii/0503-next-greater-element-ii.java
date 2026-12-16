class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        Stack<Integer> st = new Stack<>();
        

        for(int i=2*n-1; i>=0; i--){
            int idx = i % n;
            while(st.size() > 0 && nums[st.peek()] <= nums[idx]){
                st.pop();
            }
            ans[idx] = st.isEmpty() ? -1 : nums[st.peek()];
            st.push(idx);
        }
        return ans;
    }
}