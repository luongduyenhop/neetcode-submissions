class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] assi = new int[128];
        char [] string = s.toCharArray();
        int left =0;
        int maxlen = 0;
        for(int i =0;i<string.length;i++){
            int current = string[i];
            left = Math.max(left, assi[current]);
            maxlen = Math.max(maxlen, i -left +1);
            assi[current] = i+1;
        }
        return maxlen;
        
    }
}
