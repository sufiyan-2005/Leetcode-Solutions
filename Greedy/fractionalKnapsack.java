class Solution {
    public double fractionalKnapsack(int[] val, int[] wt, int capacity) {
        
        double[][] ratio = new double[val.length][2];
        double maxProfit = 0;
        
        for(int i=0; i<val.length; i++){
            ratio[i][0] = i;
            ratio[i][1] = val[i] /(double)wt[i];
        }
        
          Arrays.sort(ratio, (a, b) ->Double.compare(a[1], b[1]));
            
        for(int i=ratio.length-1; i>=0; i--){
            int idx = (int)ratio[i][0];
            
            if(capacity >= wt[idx]){
                maxProfit += val[idx];
                capacity -= wt[idx];
            }else{
                maxProfit += ratio[i][1] * capacity;
                capacity = 0;
                break;
            }
        }
        
        return maxProfit;
    }
}
