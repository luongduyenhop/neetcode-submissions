class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> eval= new ArrayDeque<>();
        for (String c: tokens){
                switch (c){
                    case "+":
                        int a = eval.pop();
                        int b=eval.pop();
                        eval.push(a+b);
                        break;
                    case "-":
                        a = eval.pop();
                        b=eval.pop();
                        eval.push(b-a);
                        break;
                    case "/":
                        a = eval.pop();
                        b=eval.pop();
                        eval.push(b/a);
                        break;
                    case"*" :
                        a = eval.pop();
                        b=eval.pop();
                        eval.push(a*b);
                        break;
                    default:
                        eval.push(Integer.parseInt(c));
                        break;

                }
        }
        return eval.pop();
    }
}

