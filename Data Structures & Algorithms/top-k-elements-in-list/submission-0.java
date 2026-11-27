class Solution {
    public int[] topKFrequent(int[] nums, int k) {
                        Map<Integer,Integer> result = new HashMap<>();

                for( int num : nums){
                    result.put(num,result.getOrDefault(num,0)+1);
                }
                List<Map.Entry<Integer,Integer>> entryList = new ArrayList<>(result.entrySet());
                entryList.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));
                return entryList.stream().limit(k).mapToInt(Map.Entry::getKey).toArray();

    }
}
