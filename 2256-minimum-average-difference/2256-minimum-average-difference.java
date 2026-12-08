class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] prefix = new long[nums.length];
        prefix[0] = nums[0];

        for(int i=1;i<nums.length;i++){
            prefix[i] = prefix[i-1]+nums[i];
        }

        long min = Long.MAX_VALUE;
        int ans = -1;

        for(int i=0;i<nums.length;i++){
            long first = prefix[i]/(i+1);
            long second = 0;
            if(nums.length-i-1==0){
                second = prefix[nums.length-1]-prefix[i];
            }else{
                second = ((prefix[nums.length-1]-prefix[i])/(nums.length-i-1));
            }
            
            long diff = Math.abs(first-second);
            if(min>diff){
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}