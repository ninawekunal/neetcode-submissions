class Solution {
    public int search(int[] nums, int target) {
        
        int n = nums.length;
        int l = 0, r = n - 1;
        // find the l and r for which part to search in
        // [3,5,6,0,1,2]
        // [0,1,2,3,4,5]
        /**
        [3,1], 3
        [0,1]
        **/
        while (l <= r) {
            int mid = l + (r - l)/2;
            if (nums[mid] == target) return mid;
            if (nums[l] <= nums[mid]) {
                // [l, mid] is sorted
                if (nums[l] <= target && target <= nums[mid]) {
                    // the target exists in the left half
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            } else {
                // [mid, r] right half is sorted
                if (nums[mid] <= target && target <= nums[r]) {
                    // target in right half
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            }
        }
        return -1;
    }
}
