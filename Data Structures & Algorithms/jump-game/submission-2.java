class Solution {
    public boolean canJump(int[] nums) {
        int[] dp = new int[nums.length + 1];
        dp[nums.length - 1] = 1; // 1 = true, 0 = unvisited, -1 = false
        return canReachEndFrom(nums, 0, dp);
    }

    boolean canReachEndFrom(int[] nums, int i, int[] dp) { 
        if (i == nums.length - 1) return true;
        if (i >= nums.length || nums[i] == 0 || dp[i] == -1) {
            dp[i] = -1;
            return false;
        }
        if (dp[i] == 1) return true;
        int jumpLen = nums[i];
        for (int step = 1; step <= jumpLen; step++) {
            int stepLen = Math.min(i + step, nums.length - 1);
            if (canReachEndFrom(nums, stepLen, dp)) {
                dp[i] = 1;
                return true;
            }
        }
        dp[i] = -1;
        return false;
    }
}
