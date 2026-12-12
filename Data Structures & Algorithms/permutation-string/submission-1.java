class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
         int k = s1.length();
         char[] n = s2.toCharArray();
         int [] freq = new int[26];
         int [] target = new int[26];
         char [] string1 = s1.toCharArray();
         if(n.length<k) return false;
         for(int i = 0;i<k;i++){
              freq[n[i]-'a']++;  
              target[string1[i]-'a']++;
         }   
         
         for(int i =k;i<n.length;i++){
            if(Arrays.equals(freq,target)){
                return true;
            }
            
            char newchar = n[i];
            char oldchar = n[i-k];
            freq[newchar - 'a']++;
            freq[oldchar-'a']--;
                
            }
            
        if(Arrays.equals(freq,target)){
                return true;
            }
        return false;
    }
}
