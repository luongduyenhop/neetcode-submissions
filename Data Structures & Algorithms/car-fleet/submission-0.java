class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
      Deque<Double> stack = new ArrayDeque<>();
        int n = position.length;
        int [][] cars = new int[n][2];
        for(int i =0;i<n;i++){
            cars[i][0] = position[i];
            cars[i][1]= speed[i];
        }
        Arrays.sort(cars,(a,b)-> Integer.compare(b[0],a[0]));

        for(int i = 0; i< n;i++){
            double time = (double) (target - cars[i][0])/cars[i][1];
           
            if(!stack.isEmpty() && time > stack.peek()){
                stack.push(time);
            }else  if(stack.isEmpty()){
                stack.push(time);
                continue;
            }

        }
        return stack.size();  
    }
}
