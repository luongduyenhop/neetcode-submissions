class Solution {
    public boolean hasDuplicate(int[] nums) {
        Queue<Integer>q = new LinkedList<>();
        for(int i=0;i<nums.length;i++){
            if(q.contains(nums[i])){
              return true;
            }else{
                q.add(nums[i]);
            }
        }
        return false;
    }
}