class Solution {
    public int trap(int[] height) {
        int l  = 0;
        int r = height.length - 1;
        int maxR = 0;
        int maxL = 0;
        int water = 0; //
        while(l < r){
            if(height[l] <= height[r]){
                maxL = Math.max(height[l],maxL);
                water += maxL - height[l];
                l++;
            }
            else{
                maxR = Math.max(height[r],maxR);
                water += maxR - height[r];
                r--;
            }
        }

        return water;
    }
}  