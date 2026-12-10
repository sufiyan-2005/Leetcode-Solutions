class Solution {
    public boolean canMeasureWater(int x, int y, int target) {
        if(target == 0){
            return true;
        }

         if(x + y < target) {
            return false;
        }

        return target % gcd(x, y) == 0;
    }

    public int gcd(int a , int b){
        if(b == 0){
            return a;
        }

        return gcd(b , a % b);
    }

}