class Solution {
    public int deleteAndEarn(int[] nums) {
        Map<Integer, Integer> numCounts = new HashMap<>();

        for (int num: nums) numCounts.put(num, numCounts.getOrDefault(num, 0) + 1);
        
        List<Integer> keys = new ArrayList<>(numCounts.keySet());
        Collections.sort(keys);
        int[] dp = new int[keys.size() + 1];
        return maxEarningFrom(keys, 0, numCounts, dp);
    }

    // Get the max earning from index i
    int maxEarningFrom(List<Integer> nums, int i, Map<Integer, Integer> numCounts, int[] dp) {
        if (i >= nums.size()) return 0; // no choice

        if (dp[i] != 0) return dp[i];

        int num = nums.get(i);
        int c1 = maxEarningFrom(nums, i + 1, numCounts, dp); // skip nums[i]
        int earn = num * numCounts.get(num);
        int c2 = 0;
        if (i + 1 <= nums.size() - 1 && nums.get(i + 1) - 1 == num) {
            // go to i + 2;
            c2 = Math.max(c2, earn + maxEarningFrom(nums, i + 2, numCounts, dp));
        } else {
            // can safely go to i + 1;
            c2 = Math.max(c2, earn + maxEarningFrom(nums, i + 1, numCounts, dp));  // Take nums[i]
        }
        dp[i] = Math.max(c1, c2);
        return dp[i];
    }
}
