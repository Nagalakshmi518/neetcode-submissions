class Solution {
    public int maxArea(int[] heights) {
        int maxi=0;
        int left =0;
        int right=heights.length-1;
        while(left<right){
            int curr=Math.min(heights[left],heights[right])*(right-left);
            maxi=Math.max(curr,maxi);
            if(heights[left]<heights[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxi;
    }
}
