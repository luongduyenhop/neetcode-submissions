class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length-1;
        int maxArea = 0;
        while (left < right){
            int width = right - left;
            int height = Math.min(heights[left],heights[right]);
            if(width* height > maxArea){
                maxArea = width * height;
            } 
            if(height == heights[left]){
                left ++;
            }else {
                right --;
            }
        }
        return maxArea;
    }
}
