class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int n = nums.length;
        int len = 1;
        int inc = 1 , dec = 1;
        for(int i=0;i<n;i++){
            if(i+1<n && nums[i]>nums[i+1]){
                inc = 1;
                dec++;
            }

            else if(i+1<n && nums[i]<nums[i+1]){
                inc++;
                dec = 1;
            }

            else{
                inc = 1;
                dec = 1;
            }

            len = Math.max(len,Math.max(dec,inc));
        }
        return len;
    }
}