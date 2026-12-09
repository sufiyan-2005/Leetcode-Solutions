class Solution {
    public int findMinSum(int[] a, int[] b) {
        // code here
        Arrays.sort(a);
        Arrays.sort(b);
        
        int minDiff = 0;
        
        for(int i=0; i<a.length; i++){
            minDiff += Math.abs(a[i] - b[i]);
        }
        return minDiff;
    }
}
