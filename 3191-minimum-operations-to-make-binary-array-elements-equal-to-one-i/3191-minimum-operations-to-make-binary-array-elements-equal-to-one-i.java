class Solution {

    //  use xor approach
    public int minOperations(int[] nums) {
        int count = 0;

        for(int i=0;i<nums.length-2;i++){
            if(nums[i]==0){
                for(int j=i;j<i+3 && j<nums.length;j++){
                    if(nums[j]==0) nums[j]=1;
                    else nums[j] = 0;
                }

                count++;
            }
        }

        for(int x : nums){
            System.out.println(x);
        }

        for(int x : nums){
            if(x==0) return -1;
        }

        return count;
    }
}