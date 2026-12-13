class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> l = new ArrayList<>();
        helper(nums,l,new ArrayList<>(),0);

        l.sort((a,b)->{
            int n = Math.min(a.size(),b.size());

            for(int i=0;i<n;i++){
                if(!a.get(i).equals(b.get(i))){
                    return a.get(i)-b.get(i);
                }
            }

            return a.size()-b.size();
        });

        LinkedHashSet<List<Integer>> st = new LinkedHashSet<>();
        for(List<Integer> x : l){
            st.add(x);
        }

        List<List<Integer>> l2 = new ArrayList<>();
        for(List<Integer> x : st){
            l2.add(x);
        }

        return l2;
    }

    public void helper(int[] nums,List<List<Integer>> l,List<Integer> x,int i){
        if(i>=nums.length){
            l.add(new ArrayList<>(x));
            return;
        }

        if(i<nums.length){
            x.add(nums[i]);
            helper(nums,l,x,i+1);
            x.remove(x.size()-1);
        }

        helper(nums,l,x,i+1);
    }
}