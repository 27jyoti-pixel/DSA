class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> l = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];

        helper(nums,l,new ArrayList<>(),0,visited);
        HashSet<List<Integer>> st = new HashSet<>();
        for(List<Integer> x : l){
            st.add(x);
        }

        List<List<Integer>> ans = new ArrayList<>();
        for(List<Integer> x : st){
            ans.add(x);
        }

        return ans;
    }

    public void helper(int[] nums,List<List<Integer>> l,List<Integer> x,int i,boolean[] visited){
        if(x.size()==nums.length){
            l.add(new ArrayList<>(x));
            return;
        }

        for(int j=0;j<nums.length;j++){
            if(!visited[j]){
                visited[j] = true;
                x.add(nums[j]);
                helper(nums,l,x,j+1,visited);
                visited[j] = false;
                x.remove(x.size()-1);
            }
        }
    }
}
