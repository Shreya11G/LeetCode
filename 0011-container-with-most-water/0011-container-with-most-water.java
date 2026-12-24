class Solution {
    public int maxArea(int[] height) {
        int i=0;
        int j =height.length-1;
        int n =height.length;
        int max =0;
        while(i<j){
            int h=Math.min(height[i], height[j]);
            max=Math.max(max, h*(j-i));
            if(height[i]<=height[j]){
                i++;
            }else{
                j--;
            }
        }
        return max;
    }
}