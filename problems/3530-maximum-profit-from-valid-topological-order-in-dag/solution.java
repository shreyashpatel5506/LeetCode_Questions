import java.util.Arrays;

class Solution {
    private int[] memo;
    private int[][] arr;
    private int[] prvs;
    private int n;

    public int maxProfit(int n, int[][] edges, int[] score) {
        this.n = n;
        this.arr = new int[n][2];
        for (int i = 0; i < n; i++) {
            arr[i][0] = score[i];
            arr[i][1] = i;
        }
        
        // Sort nodes by score in ascending order for greedy pruning
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        // Build prerequisite bitmasks for each node
        this.prvs = new int[n];
        for (int[] edge : edges) {
            prvs[edge[1]] |= (1 << edge[0]);
        }

        // Initialize memoization array (-1 indicates unvisited state)
        this.memo = new int[1 << n];
        Arrays.fill(memo, -1);

        return dfs(0, 0);
    }

    private int dfs(int mask, int step) {
        if (step == n) {
            return 0;
        }
        if (memo[mask] != -1) {
            return memo[mask];
        }

        boolean hasBlockedSmaller = false;
        int maxVal = 0;

        for (int j = 0; j < n; j++) {
            int node = arr[j][1];
            int nodeScore = arr[j][0];

            // Skip if node is already visited
            if ((mask & (1 << node)) != 0) {
                continue;
            }

            // Check if all prerequisites for this node are met
            if ((mask | prvs[node]) == mask) {
                int currentProfit = nodeScore * (step + 1) + dfs(mask | (1 << node), step + 1);
                maxVal = Math.max(maxVal, currentProfit);

                // Greedy pruning: if no smaller-score node was blocked, this is strictly optimal
                if (!hasBlockedSmaller) {
                    break;
                }
            } else {
                hasBlockedSmaller = true;
            }
        }

        return memo[mask] = maxVal;
    }
}
