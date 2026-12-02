class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
       int  n = temperatures.length;
                int [] rs = new int[n];
                Deque<Integer> stack = new ArrayDeque<>();
                for (int i = 0;i<n ;i ++){
                        while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]){
                                int prev = stack.pop();
                                rs[prev] = i - prev;
                        }
                        stack.push(i);
                }
                return rs;
    }
}
