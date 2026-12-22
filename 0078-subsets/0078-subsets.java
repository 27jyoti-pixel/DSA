class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        List<List<Integer>> l = new ArrayList<>();
        for(int i=0;i<(1<<n);i++){
            List<Integer> x = new ArrayList<>();
            for(int j=0;j<n;j++){
                int t = i&(1<<j);
                if(t!=0){
                    x.add(nums[j]);
                }
            }
            l.add(x);
        }

        return l;
    }
}