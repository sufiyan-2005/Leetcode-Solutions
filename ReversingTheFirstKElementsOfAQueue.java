
class Solution {
    public Queue<Integer> reverseFirstK(Queue<Integer> q, int k) {
        if(k <= 0 || k > q.size()) {
                    return q;
                }
        Stack<Integer> st = new Stack<>();

        // Step 1: First K elements stack mein daalo
        for(int i = 0; i < k; i++) {
            st.push(q.remove());
        }

        // Step 2: Stack se elements wapas Queue mein daalo
        while(!st.isEmpty()) {
            q.add(st.pop());
        }

        // Step 3: Remaining elements ko end mein shift karo
        int size = q.size();

        for(int i = 0; i < size - k; i++) {
            q.add(q.remove());
        }

        return q;
    }
}
