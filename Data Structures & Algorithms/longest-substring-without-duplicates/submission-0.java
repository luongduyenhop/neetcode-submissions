class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        char [] string = s.toCharArray();
        int maxlen = 0;
        int left = 0;
        for(int right = 0;right < string.length;right++){
            while(set.contains(string[right])){
                  set.remove(string[left]);
                left ++;
                }
                set.add(string[right]);
                
            
               
            
           
            maxlen = Math.max(maxlen,set.size());
        }
        return Math.max(maxlen,set.size());
    }
}
