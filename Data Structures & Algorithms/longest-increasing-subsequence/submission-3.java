class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n + 1][n + 1];
        for (int[] row: dp) {
            Arrays.fill(row, -1);
        }
        return longest(nums, -1, 0, dp);
    }

    // longest (i) -> len of longest sub starting at index i -> end
    int longest (int[] nums, int prevIndex, int i, int[][] dp) {
        // length of the LIS from index i
        if (i == nums.length) {
            return 0;
        }
        if (dp[i][prevIndex + 1] != -1) return dp[i][prevIndex + 1];
        // [1,3,2,3]
        if (prevIndex == -1 || nums[prevIndex] < nums[i]) {
            // can take this one
            int taken = 1 + longest(nums, i, i + 1, dp);
            int skipped = longest(nums, prevIndex, i + 1, dp);
            dp[i][prevIndex + 1] = Math.max(taken, skipped);
            return dp[i][prevIndex + 1];
        } else {
            // Otherwise skip this element
            dp[i][prevIndex + 1] = longest(nums, prevIndex, i + 1, dp);
            return dp[i][prevIndex + 1];
        }
    }
}
