int n = deadline.length;

        int[][] jobs = new int[n][2];

        for(int i = 0; i < n; i++) {
            jobs[i][0] = deadline[i];
            jobs[i][1] = profit[i];
        }

        // Sort according to profit (descending)
        Arrays.sort(jobs, (a, b) -> b[1] - a[1]);

        int maxDeadline = 0;

        for(int d : deadline) {
            maxDeadline = Math.max(maxDeadline, d);
        }

        boolean[] slots = new boolean[maxDeadline + 1];

        int count = 0;
        int totalProfit = 0;

        for(int i = 0; i < n; i++) {

            int currDeadline = jobs[i][0];
            int currProfit = jobs[i][1];

            // Find available slot
            for(int j = currDeadline; j > 0; j--) {

                if(!slots[j]) {

                    slots[j] = true;
                    count++;
                    totalProfit += currProfit;

                    break;
                }
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        ans.add(count);
        ans.add(totalProfit);

        return ans;
