class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        LinkedHashSet<List<Integer>> l = new LinkedHashSet<>();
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

        List<List<Integer>> ans = new ArrayList<>();
        for(List<Integer> x : l){
            ans.add(x);
        }

        return ans;
    }
}