class Solution {

  public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
           
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();
    }

   
    public List<String> decode(String s) {
        List<String> result = new ArrayList<>();
        int i = 0;

        while (i < s.length()) {
           
            int hashIndex = s.indexOf('#', i);

            
            int length = Integer.parseInt(s.substring(i, hashIndex));

            
            int start = hashIndex + 1;
            int end = start + length;
            result.add(s.substring(start, end));

        
            i = end;
        }

        return result;
    }
}
