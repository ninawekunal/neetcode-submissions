class Solution {
    public int[] dailyTemperatures(int[] temps) {
        Deque<Integer> stack = new ArrayDeque<>(); // 

        int[] res = new int[temps.length];
        /**
            index = [0,  1, 2, 3, 4, 5, 6]
            temps = [30,38,30,36,35,40,28]
            stack = [0, ]

        **/
        for (int i = 0; i < temps.length; i++) {
            int temp = temps[i];
            while (!stack.isEmpty() && temps[stack.peek()] < temp) {
                // current temp resolves all those smaller temps
                int top = stack.pop();
                res[top] = i - top;
            }
            stack.push(i);
        }
        return res;
    }
}
