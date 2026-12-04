class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        Deque<Integer> q = new ArrayDeque<>();
        int[] ans = new int[n-k+1]; 
        int curr_window = 0;

        for(int i=0; i<k; i++){
            while(!q.isEmpty() && nums[q.peekLast()] < nums[i]){
                q.pollLast();
            }
            q.offer(i);
        }
        ans[curr_window++] = nums[q.peek()];

        for(int i=k; i<n; i++){
            while(!q.isEmpty() && nums[q.peekLast()] < nums[i]){
                q.pollLast();
            }
            while(!q.isEmpty() && q.peek() < i-k+1){
                q.poll();
            }
            q.offer(i);
            ans[curr_window++] = nums[q.peek()];
        }
        return ans;
    }
}