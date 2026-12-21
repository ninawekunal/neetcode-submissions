class Solution {
    public int deleteAndEarn(int[] nums) {
        Map<Integer, Integer> numCounts = new HashMap<>();

        for (int num: nums) numCounts.put(num, numCounts.getOrDefault(num, 0) + 1);
        
        List<Integer> keys = new ArrayList<>(numCounts.keySet());
        Collections.sort(keys);
        int[] dp = new int[keys.size() + 1];

        for (int i = keys.size() - 1; i >= 0; i--) {
            int num = keys.get(i);
            int c1 = dp[i + 1]; // skip current element
            int earn = num * numCounts.get(num);
            
            int c2 = 0;
            if (i + 1 <= keys.size() - 1 && keys.get(i + 1) - 1 == num) {
                // go to i + 2;
                c2 = Math.max(c2, earn + dp[i + 2]);
            } else {
                c2 = Math.max(c2, earn + dp[i + 1]);
            }
            dp[i] = Math.max(c1, c2);
        }

        return dp[0];
    }
}

//     // Get the max earning from index i
//     int maxEarningFrom(List<Integer> nums, int i, Map<Integer, Integer> numCounts, int[] dp) {
//         if (i >= nums.size()) return 0; // no choice

//         if (dp[i] != 0) return dp[i];

//         int num = nums.get(i);
//         int c1 = maxEarningFrom(nums, i + 1, numCounts, dp); // skip nums[i]
//         int earn = num * numCounts.get(num);
//         int c2 = 0;
//         if (i + 1 <= nums.size() - 1 && nums.get(i + 1) - 1 == num) {
//             // go to i + 2;
//             c2 = Math.max(c2, earn + maxEarningFrom(nums, i + 2, numCounts, dp));
//         } else {
//             // can safely go to i + 1;
//             c2 = Math.max(c2, earn + maxEarningFrom(nums, i + 1, numCounts, dp));  // Take nums[i]
//         }
//         dp[i] = Math.max(c1, c2);
//         return dp[i];
//     }
// }
