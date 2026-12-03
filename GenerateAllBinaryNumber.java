
class Solution {
    public ArrayList<String> generateBinary(int n) {

        ArrayList<String> ans = new ArrayList<>();
        Queue<String> q = new LinkedList<>();

        // Initially add 1
        q.add("1");

        for (int i = 0; i < n; i++) {

            // Remove front element
            String curr = q.poll();

            // Store in answer
            ans.add(curr);

            // Generate next binary numbers
            q.add(curr + "0");
            q.add(curr + "1");
        }

        return ans;
    }
}
