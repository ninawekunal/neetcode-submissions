class Solution {
    public int subarraySum(int[] nums, int k) {
        // nums = [2,-1,1,2], k = 2
        /**
            sum = 4, target = 0, res = 3
            sumSeen = {0:3, -1: 1, }
        */
        int sum = 0;
        Map<Integer, Integer> sumSeen = new HashMap<>();

        sumSeen.put(0, 1);

        int count = 0;
        for (int num: nums) {
            sum += num;
            int target = sum - k;
            if (sumSeen.containsKey(target)) count += sumSeen.get(target);
            sumSeen.put(sum, sumSeen.getOrDefault(sum, 0) + 1);
        }
        return count;
    }
}