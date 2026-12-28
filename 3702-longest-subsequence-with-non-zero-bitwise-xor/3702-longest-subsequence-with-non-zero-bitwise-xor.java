class Solution {
    public int longestSubsequence(int[] nums) {
        int xor = 0;
        boolean zero = false;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0) zero = true;
            else{
                zero = false;
                break;
            }
        }

        for(int x : nums){
            xor^=x;
        }

        System.out.println(xor);

        if(zero) return 0;
        if(xor==0) return nums.length-1;
        return nums.length;
    }
}