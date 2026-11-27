class Solution {
    public boolean isAnagram(String s, String t) {
      if(s.length() != t.length()){
            return false;
        }
        char [] test = s.toCharArray();
        char [] tChar= t.toCharArray();
        HashMap<Character,Integer> rs = new HashMap<>();
        HashMap<Character,Integer> rs2 = new HashMap<>();
        for(int i = 0 ;i < test.length;i++){
            rs.put(test[i],rs.getOrDefault(test[i],0)+1);
        }
        for(int i = 0 ;i < tChar.length;i++){
            rs2.put(tChar[i],rs2.getOrDefault(tChar[i],0)+1);
        }
        if(!rs.equals(rs2)){
            return false;
        }
        return true;
    }
}
