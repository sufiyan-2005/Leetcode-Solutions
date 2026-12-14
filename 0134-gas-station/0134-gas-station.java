class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int totalGas = 0 , totalCost = 0;

        //calculating total Gas
        for(int val : gas){
            totalGas += val;
        }

        //calculating total cost
        for(int val : cost){
            totalCost += val;
        }

        // soln doesn't exist because we haven't enought gas to travel;
        if(totalGas < totalCost){
            return -1;
        }

        int start = 0;
        int currGas = 0;
        int answer = 0;

        for(int i=0; i<gas.length; i++){

            currGas += gas[i] - cost[i];

            if(currGas < 0){
                start = i + 1;
                currGas = 0;
            } 
        }
        return start;
    }
}