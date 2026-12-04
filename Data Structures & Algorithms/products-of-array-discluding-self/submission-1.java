class Solution {
    public int[] productExceptSelf(int[] nums) {
       int n = nums.length;
        int [] rs = new int[n];
        int hasZero = -1;
        int countZero =0;
        int result = 1;
        for(int i = 0;i<n;i++){
            if (nums[i]==0){
                hasZero = i;
                countZero++;
                continue;
            }
            result = result * nums[i];
        }
        if(countZero == 1) {
            rs[hasZero] = result;
            return rs;
        }else if(countZero >=2){
            return rs;
        }

        for(int i =0;i<n;i++){
            rs[i]=result/ nums[i];
        }
        return rs;
    }
}  
