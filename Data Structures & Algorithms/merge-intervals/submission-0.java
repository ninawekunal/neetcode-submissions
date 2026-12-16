class Solution {
    public int[][] merge(int[][] intervals) {
        if (intervals.length == 1) return intervals;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();
        merged.add(intervals[0]);

        for (int i = 1; i < intervals.length; i++) {
            int[] prev = merged.getLast();
            int[] current = intervals[i];

            if (current[0] <= prev[1]) {
                // overlapping
                int[] newInterval = {Math.min(current[0], prev[0]), Math.max(prev[1], current[1])};
                merged.removeLast();
                merged.add(newInterval);
            } else {
                // non-overlapping
                merged.add(current);
            }
        }
        return merged.toArray(new int[merged.size()][2]);
    }
}
