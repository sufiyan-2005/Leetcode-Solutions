class Solution {
    public int findMin(int n) {
        int count = 0;
        
        int[] coins = {10 , 5, 2 , 1};
        
        for(int i=0; i<coins.length; i++){
            if(n >= coins[i]){
                count += n / coins[i];
                n = n % coins[i];
            }
        }
        return count;
    }
}
