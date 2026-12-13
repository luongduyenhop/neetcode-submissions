class Solution {
    public String minWindow(String s, String t) {
        int [] need = new int [256];
        char [] string = s.toCharArray();
        char [] tString = t.toCharArray();
        int missing = tString.length;
        if(string.length < tString.length) return "";
        for(char c: tString){
            need[c]++;
        }
        int left = 0;
        int minlen =100001;
        int minStart =0;
        for(int right = 0;right < string.length;right ++){
            if(need[string[right]]>0){
                missing --;
                
            }
                need[string[right]]--;
            
            
            while(missing == 0){
                if(minlen > right -left +1){
                    minlen = right -left +1;
                    minStart = left;
                    
                }
                if(++need[string[left]]>0){
                    missing ++;
                }
                left ++;

            }
        }
        if(minlen ==100001){
            return "";
        }
        return s.substring(minStart, minStart + minlen);
    }
}
