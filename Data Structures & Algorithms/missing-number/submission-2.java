class Solution {
    public int missingNumber(int[] nums) {
        int sumWithout = 0;
        for (int num: nums) sumWithout += num;
        int n = nums.length;
        int sumAll = n * (n + 1) / 2;
        // Sum of elements up to n -> 
        return sumAll - sumWithout;
    }
}
