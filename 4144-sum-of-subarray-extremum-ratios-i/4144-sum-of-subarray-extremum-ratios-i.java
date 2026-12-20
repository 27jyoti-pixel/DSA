class Solution {
    public double extremumRatioSum(int[] nums) {
        double sum = 0;

        for(int i=0;i<nums.length;i++){
            int mn = Integer.MAX_VALUE;
            int mx = Integer.MIN_VALUE;

            for(int j=i;j<nums.length;j++){
                mn = Math.min(mn,nums[j]);
                mx = Math.max(mx,nums[j]);

                if(mn!=0) sum+=(mx/(mn*1.0));
            }
        }
        return sum;
    }
}