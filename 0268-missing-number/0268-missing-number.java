class Solution {
    public int missingNumber(int[] nums) {
        int i = 1;
        int ans = 0;
        Arrays.sort(nums);
        for(int j=0;j<nums.length;j++){
            ans ^=( nums[j]^i );
            i++;
        }

        return ans;
    }
}