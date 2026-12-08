class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer>stack = new ArrayDeque<>();
        int result =0;
        for(int i =0;i<tokens.length;i++){
            switch(tokens[i]){
                case "+":
                int a = stack.pop();
                int b = stack.pop();
                result = a+b;
                stack.push(result);
                break;
                case "-":
                a = stack.pop();
                b = stack.pop();
                result = b-a;
                stack.push(result);
                break;
                case "/":
                a = stack.pop();
                b = stack.pop();
                result = b/a;
                stack.push(result);
                break;
                case "*":
                a = stack.pop();
                b = stack.pop();
                result = a*b;
                stack.push(result);
                break;
                default:
                stack.push(Integer.parseInt(tokens[i]));
                break;
            }
        }
        return stack.peek();
    }
}
