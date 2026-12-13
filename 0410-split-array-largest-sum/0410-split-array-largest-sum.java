class Solution {
    public boolean isValid(int[] nums , int limit , int k){
        int val = nums[0];
        int count = 1;

        for(int i=1; i<nums.length; i++){
            val += nums[i];
            if(val > limit){
                count++;
                val = nums[i];
            }
        }
        return count <= k;
    }

    public int splitArray(int[] nums, int k) {
        int sum = nums[0];
        int maxVal = nums[0];

        //finding total sum from the array
        for(int i=1; i<nums.length; i++){
            maxVal = Math.max(maxVal , nums[i]); // largest value in the array store in the maxVal
            sum += nums[i];        // total sum
        }

        int low = maxVal;
        int high = sum;
        int answer = 0;

        while(low <= high){

            int mid = low + (high - low) / 2;

            if(isValid(nums , mid , k)){
                answer = mid;
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return answer;
    }
}