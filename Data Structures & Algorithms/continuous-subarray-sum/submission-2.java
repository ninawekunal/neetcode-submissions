class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> remSeen = new HashMap<>(); // rem -> index
        int n = nums.length;
        int[] pre = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            pre[i] = pre[i - 1] + nums[i - 1];
        }

        for (int i = 0; i <= n; i++) {
            int rem = pre[i] % k;
            // Have I seen this rem before? 
            if (remSeen.containsKey(rem)) {
                // are there at least two elements in between?
                int j = remSeen.get(rem);
                if (i - j >= 2) return true;
            } else {
                remSeen.put(rem, i);
            }
        }
        return false;
    }
}