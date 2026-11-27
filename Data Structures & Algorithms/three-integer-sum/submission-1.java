class Solution {
     public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int i =0;


        List<List<Integer>> result = new ArrayList<>();
        for (;i<nums.length-2;i++){
            if (nums[i] > 0) break;
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int j=nums.length-1;
            int k=i+1;
            while (k<j){
                if(nums[k]+nums[j]<-nums[i]){
                    k++;
                }else if(nums[k]+nums[j]>-nums[i]){
                    j--;
                }else {
                    result.add(Arrays.asList(nums[i],nums[k],nums[j]));
                
                k++;
                j--;
                while (k < j && nums[k] == nums[k - 1]) k++;
                while (k < j && nums[j] == nums[j + 1]) j--;
                }
            }
        }
        return result;

    }
}
