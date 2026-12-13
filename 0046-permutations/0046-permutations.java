class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> l = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];
        helper(l,nums,new ArrayList<>(),0,visited);
        return l;
    }

    public void helper(List<List<Integer>> l,int[] nums,List<Integer> x,int i,boolean[] visited){
        if(x.size()>=nums.length){
            l.add(new ArrayList<>(x));
            return;
        }

        for(int j=0;j<nums.length;j++){
            if(!visited[j]){
                visited[j] = true;
                x.add(nums[j]);
                helper(l,nums,x,j+1,visited);
                x.remove(x.size()-1);
                visited[j] = false;
            }
        }
    }
}