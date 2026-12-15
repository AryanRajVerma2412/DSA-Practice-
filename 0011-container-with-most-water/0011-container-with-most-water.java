class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int i=0;
        int j=n-1;
        int ans = Integer.MIN_VALUE;
        while(i<j){
            int product = Math.min(height[i],height[j]) * (j-i);
            ans = Math.max(ans, product);
            if(height[i]<height[j]) i++;
            else j--;
        }
        return ans;
    }
}