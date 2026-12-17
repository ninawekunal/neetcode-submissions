class Solution {
    public int missingNumber(int[] nums) {
        int sumWithout = 0;
        for (int num: nums) sumWithout += num;
        int sumWith = 0;
        for (int i = 0; i <= nums.length; i++) {
            sumWith += i;
        }
        return sumWith - sumWithout;
    }
}
