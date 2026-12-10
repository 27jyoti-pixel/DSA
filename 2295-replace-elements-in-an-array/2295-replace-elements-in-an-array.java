class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        LinkedHashMap<Integer,Integer> mp = new LinkedHashMap<>();
        int[] ans = new int[nums.length];
        for(int i=0;i<ans.length;i++){
            ans[i] = nums[i];
        }

        for(int i=0;i<nums.length;i++){
            mp.put(ans[i],i);
        }

        for(int i=0;i<operations.length;i++){
            if(mp.containsKey(operations[i][0])){
                int idx = mp.get(operations[i][0]);
                ans[idx] = operations[i][1];
                mp.put(operations[i][1],idx);
            }
        }

        return ans;
    }
}