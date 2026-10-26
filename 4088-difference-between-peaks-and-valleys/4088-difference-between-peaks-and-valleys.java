class Solution {
    public int peakValleyDifference(int[] nums) {
        int peak = 0 , valley = 0;
        for(int i=0;i<nums.length;i++){
            if(i-1>=0 && i+1<nums.length && (nums[i]>nums[i-1]) && (nums[i]>nums[i+1])){
                peak+=nums[i];
            }
            if(i-1>=0 && i+1<nums.length && (nums[i]<nums[i-1]) && (nums[i]<nums[i+1])){
                valley+=nums[i];
            }
        }
        return peak-valley;
    }
}