
class Solution {

    int find(int[] parent, int x) {
        if (parent[x] == x) {
            return x;
        }

        return parent[x] = find(parent, parent[x]);
    }

    public ArrayList<Integer> jobSequencing(int[] deadline, int[] profit) {

        int n = deadline.length;

        int[][] jobs = new int[n][2];

        int maxDeadline = 0;

        for (int i = 0; i < n; i++) {
            jobs[i][0] = deadline[i];
            jobs[i][1] = profit[i];

            maxDeadline = Math.max(maxDeadline, deadline[i]);
        }

        // Sort by descending profit
        Arrays.sort(jobs, (a, b) -> b[1] - a[1]);

        int[] parent = new int[maxDeadline + 1];

        for (int i = 0; i <= maxDeadline; i++) {
            parent[i] = i;
        }

        int count = 0;
        int totalProfit = 0;

        for (int i = 0; i < n; i++) {

            int d = jobs[i][0];
            int p = jobs[i][1];

            // Find latest available slot
            int availableSlot = find(parent, d);

            if (availableSlot > 0) {

                count++;
                totalProfit += p;

                // Mark this slot as occupied
                parent[availableSlot] =
                    find(parent, availableSlot - 1);
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        ans.add(count);
        ans.add(totalProfit);

        return ans;
    }
}
