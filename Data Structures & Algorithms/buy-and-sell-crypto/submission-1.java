class Solution {
    public int maxProfit(int[] prices) {
       int maxPr = 0;
        int left =0;
        for(int i = 1;i<prices.length;i++){
            if(prices[i]>prices[left]){
                maxPr=Math.max(maxPr,prices[i]-prices[left]);
            } else {
                left =i;
            }
        }
        return maxPr;
    }
}
