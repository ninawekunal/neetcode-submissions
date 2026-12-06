class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> seen = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            seen.add(num);
        }
        int longest = 0;
        for (int num: nums) {
            if (!seen.contains(num - 1)) {
                // start of sequence
                int nextNum = num + 1;
                int count = 1;
                while (seen.contains(nextNum)) {
                    count++;
                    nextNum = nextNum + 1;
                }
                longest = Math.max(longest, count);
            }
        }
        return longest;
    }
}
