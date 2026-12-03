
class Solution {
    public long minCost(long[] arr) {

        PriorityQueue<Long> pq = new PriorityQueue<>();

        // Add all ropes into Min Heap
        for (long x : arr) {
            pq.add(x);
        }

        long cost = 0;

        // Connect until only one rope remains
        while (pq.size() > 1) {

            long first = pq.poll();
            long second = pq.poll();

            long sum = first + second;

            cost += sum;

            pq.add(sum);
        }

        return cost;
    }
}
