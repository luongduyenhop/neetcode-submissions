class Solution {
    public boolean isValid(String s) {
        Deque<Character> deque = new ArrayDeque<>();
        char [] string = s.toCharArray();
        if(string.length % 2 != 0){
            return false;
        }
        for(char c: string){
           switch (c){
               case '(':
                   deque.push(')');
                   break;
               case '{':
                   deque.push('}');
                   break;
               case '[':
                   deque.push(']');
                    break;
               default:
                   if (deque.isEmpty() || deque.pop() != c){
                       return false;
                   }
                   break;
           }
           
        }
         if (!deque.isEmpty()){
            return false;
        }
        return true;
    }
}
