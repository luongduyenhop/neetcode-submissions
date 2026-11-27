class Solution {
    public int[] twoSum(int[] nums, int target) {
       HashMap<Integer,Integer> rs = new HashMap<>();
        int [] result = new int[2];
        int remain = 0;
        for (int i = 0;i<nums.length;i++){
            remain = target - nums[i];
            if(rs.containsKey(remain)){
                result[0] = rs.get(remain);
                result[1] = i;
                return result;
            }
            rs.put(nums[i],i);

        }
        return result;
    }
}
