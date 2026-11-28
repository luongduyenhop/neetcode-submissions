class Solution {
    public int evalRPN(String[] tokens) {
         Stack<Integer> eval= new Stack<>();
        for (String c: tokens){
            if(eval.isEmpty()){
                eval.push(Integer.parseInt(c));
                continue;
            }
            if(!Set.of("+","-","*","/").contains(c)){
                eval.push(Integer.parseInt(c));

            } else {
                Integer a = eval.pop();
                Integer b=eval.pop();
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
