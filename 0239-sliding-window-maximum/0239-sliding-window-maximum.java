class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> q = new ArrayDeque<>();
        int n = nums.length;
        int[] ans = new int[n-k+1];
        int curr_window = 0;

        for(int i=0; i<k; i++){
            while(!q.isEmpty() && nums[q.peekLast()] < nums[i]){  //peekLast() → Last element return karta jai, remove nahi karta.
                q.pollLast();    // pollLast() = Rear se remove
            }
            q.offer(i);            //offer() = Rear mein insert
        }
        ans[curr_window++] = nums[q.peek()];

        // now here check for remaining elements in the array
        for(int i=k; i<n; i++){
            while(!q.isEmpty() && nums[q.peekLast()] < nums[i]){ 
                q.pollLast();    // pollLast() = Rear se remove
            }
            while(!q.isEmpty() && q.peek() < i-k+1){
                q.poll();              // poll() = Front se remove
            }
            q.offer(i);
            ans[curr_window++] = nums[q.peek()];
        }
        return ans;
    }
}