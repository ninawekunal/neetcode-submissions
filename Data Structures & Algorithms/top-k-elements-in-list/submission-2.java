
class Solution {
    
    public int[] topKFrequent(int[] nums, int k) {
        
        int n = nums.length;
        Map<Integer, Integer> freq = new HashMap<>();

        for (int num: nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        // { 1: 1, 2: 2, 3: 3 }

        List<List<Integer>> freqBuckets = new ArrayList<>(n + 1); // 0 -> n - 1
        for (int i = 0; i <= n; i++) {
            freqBuckets.add(new ArrayList<>());
        }
        // [0, 1, 2, 3] -> 
        for (int num: freq.keySet()) {
            int f = freq.get(num);
            freqBuckets.get(f).add(num);
        }

        int[] res = new int[k];
        int j = 0;
        for (int i = n; i >= 0; i--) {
            for (int num: freqBuckets.get(i)) {
                if (j == k) return res;
                res[j++] = num;
            } 
        }
        return res;
    }
}