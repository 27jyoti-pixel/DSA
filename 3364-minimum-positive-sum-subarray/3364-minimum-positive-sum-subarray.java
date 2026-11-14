class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int min = Integer.MAX_VALUE;
        int n = nums.size();
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int sum = 0;
                for(int k=i;k<=j;k++){
                    sum+=nums.get(k);
                    if(k-i+1>=l && k-i+1<=r){   
                        if(sum>0) min = Math.min(min,sum);
                    }
                }
            }
        }

        return min==Integer.MAX_VALUE?-1:min;
    }
}