class Solution {
    public int[] sumEvenAfterQueries(int[] nums, int[][] queries) {
        int n = nums.length;
        int[] ans = new int[queries.length];

        for(int i=0;i<queries.length;i++){
            nums[queries[i][1]]+=queries[i][0];
            
            int sum = 0;
            for(int j=0;j<n;j++){
                if(nums[j]%2==0) sum+=nums[j];
            }
            ans[i] = sum;
        }
        return ans;
    }
}