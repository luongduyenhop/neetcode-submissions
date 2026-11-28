class Solution {
    public int evalRPN(String[] tokens) {
         Deque<Integer> eval= new ArrayDeque<>();
        Set<String> set = Set.of("+","-","*","/");
        for (String c: tokens){
            if(!set.contains(c)){
                eval.push(Integer.parseInt(c));

            } else {
                int a = eval.pop();
                int b=eval.pop();
                switch (c){
                    case "+":
                        eval.push(a+b);
                        break;
                    case "-":
                        eval.push(b-a);
                        break;
                    case "/":
                        eval.push(b/a);
                        break;
                    default:
                        eval.push(a*b);
                        break;

                }
            }
        }
        return eval.pop();
    }
}
