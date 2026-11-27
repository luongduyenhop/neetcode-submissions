class Solution {
    public boolean isPalindrome(String s) {
     int left =0;
        char[] chars = s.replaceAll("[^a-zA-Z0-9]","").toCharArray();
        int right = chars.length-1;
        while (left < right ){
            if (Character.toLowerCase(chars[right]) != Character.toLowerCase(chars[left])){
                return false;
            }
            left++;
            right--;
        }



        return true;
    }
}
