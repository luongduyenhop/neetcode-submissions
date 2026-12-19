class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        int left = 1;
        Arrays.sort(piles);
        int right = piles[n-1];

        while(left < right){
            int mid = (left + right)/2;
            long total = 0;
            for(int pile: piles){
                total+=(pile+mid-1)/mid;
            }
            if(total<= h){
                right=mid;
            }else{
                left = mid + 1;
            }
            
        }
        return left;
    }
}
