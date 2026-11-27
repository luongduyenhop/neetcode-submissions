class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> result = new HashMap();
        
        for (String word:strs){
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String sortKey = new String(chars);

           
            result.computeIfAbsent(sortKey,k -> new ArrayList<>()).add(word);
        }

        return new ArrayList<>(result.values());
    }
}
