class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] pre = new long[nums.length];
        pre[0]=nums[0];
        for(int i=1;i<n;i++){
            pre[i]= pre[i-1]+nums[i];
        }
        long min = Long.MAX_VALUE;
        int ans =0;
        for(int i =0;i<n;i++){
            long left = pre[i]/(i+1);
            long right= 0;
            if(i!=n-1){
                right =(pre[n-1]-pre[i])/(n-i-1);
            }
            long curr = Math.abs(left-right);
            if(curr<min){
                min = curr;
                ans = i;
            }
        }
        return ans;
    }
}