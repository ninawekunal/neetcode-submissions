class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        /**
            At each step, we count # odd numbers seen so far.
            And ask how many times have I seen currOdds - k so far? 
            removing those subarrays will make this subarray to have exactly k odd numbers
        */

        int oddCount = 0;
        Map<Integer, Integer> odds = new HashMap<>(); // {oddCount: numTimesSeenTheseManyOdds}
        odds.put(0, 1);
        int res = 0;
        for (int num : nums) {
            oddCount += (num % 2);
            int target = oddCount - k;
            if (odds.containsKey(target)) res += odds.get(target);
            odds.put(oddCount, odds.getOrDefault(oddCount, 0) + 1);
        }
        return res;
    }
}
