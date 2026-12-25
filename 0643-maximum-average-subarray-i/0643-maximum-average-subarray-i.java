class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int i=0;
        double max=-Double.MAX_VALUE;
        int j=0;
        double sum=0.0;
        while(j<=nums.length){
            if(j>=k){
                max=Math.max(max,sum/k);
                sum-=nums[i];
                i++;
            }
            if(j!=nums.length)
            sum+=nums[j];
            j++;

        }
        return max;
    }
}