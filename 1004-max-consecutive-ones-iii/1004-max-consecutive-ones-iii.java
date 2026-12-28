class Solution {
    public int longestOnes(int[] nums, int k) {
        // int zero = 0;
        // int i=0;
        // int j=0;
        // int count=0;
        // int max=0;
        // while(j<nums.length){
        //     if(nums[j]==0){
        //     if(zero<k){
        //         zero++;
        //     }else{
        //         while(i<=j){
        //             if(nums[i]==0){
        //                 i++;
        //                 break;
        //             }
        //             i++;
        //         }
        //     }
        //     }
        //     max=Math.max(max,j-i+1);
        //     j++;
        // }
        // return max;
        int left =0;
        int maxlength=0;
        int zerocount=0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]==0){
                zerocount++;
            }
            while(zerocount>k){
                if(nums[left]==0) zerocount--;
                left++;
            }
            maxlength=Math.max(maxlength,right-left+1);
        }
        return maxlength;
    }
}