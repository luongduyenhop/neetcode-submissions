class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int [] result = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i = 0; i< temperatures.length;i++){
             if (stack.isEmpty()){
                     stack.push(i);
                     continue;
                }
                int day = stack.peek();
                while (temperatures[day] < temperatures[i]){
                   if (stack.isEmpty()||temperatures[stack.peek()] >= temperatures[i] ){
                        break;
                    }
                    result[stack.peek()] = i - stack.pop();
                }
                stack.push(i);
        }
        return result;
    }
}
