class Solution {
    public int largestRectangleArea(int[] heights) {
        int maxArea = 0;
        int[] nsr = new int[heights.length];
        int[] nsl = new int[heights.length];

        //next smaller right
        Stack<Integer> st = new Stack<>();
        for(int i=heights.length-1; i>=0; i--){
            while(!st.isEmpty() && heights[st.peek()] >= heights[i]){
                st.pop();
            }
            if(st.isEmpty()){
                nsr[i] = heights.length;
            }else{
                nsr[i] = st.peek();
            }
            st.push(i);
        }
        
        //next smaller left
        st = new Stack<>();
        for(int i=0; i<heights.length; i++){
            while(!st.isEmpty() && heights[st.peek()] >= heights[i]){
                st.pop();
            }
            if(st.isEmpty()){
                nsl[i] = -1;
            }else{
                nsl[i] = st.peek();
            }
            st.push(i);
        }
        //Now here we calculating the area 
        //width = j - i - 1  =>  nsr[i] - nsl[i] - 1;
        for(int i=0; i<heights.length; i++){
            int height = heights[i];
            int width = nsr[i] - nsl[i] - 1;
            int currArea = height * width;
            maxArea = Math.max(maxArea , currArea);
        }
        return maxArea;
    }
}