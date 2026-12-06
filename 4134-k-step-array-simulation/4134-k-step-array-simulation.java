class Solution {
    public int[] simulateArray(int[] nums, int k) {

        while(k-->0){

            int[] updated = nums.clone();

            for(int i=0;i<nums.length;i++){
                if(i>0 && nums[i]>nums[i-1]){
                    updated[i]++;
                }

                if(i<nums.length-1 && nums[i]<=nums[i+1]){
                    updated[i]-=1;
                }
            }

            nums = updated;
        }

        return nums;
    }
}