class Solution {
    public int lengthOfLongestSubstring(String s) {
        char [] strings = s.toCharArray();
        int [] ascii = new int[128];
        int left = 0;
        int maxlen =0;
        for(int right =0;right<strings.length;right ++){
            int current = strings[right];
            left = Math.max(left,ascii[current]);
            maxlen = Math.max(maxlen,right - left +1);
            ascii[current]= right+1;
        }
        return maxlen;
    }
}
