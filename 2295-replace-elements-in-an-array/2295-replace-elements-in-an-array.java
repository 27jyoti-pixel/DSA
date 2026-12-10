class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        LinkedHashMap<Integer,Integer> mp = new LinkedHashMap<>();

        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],i);
        }

        for(int i=0;i<operations.length;i++){
            if(mp.containsKey(operations[i][0])){
                int idx = mp.get(operations[i][0]);
                nums[idx] = operations[i][1];
                mp.put(operations[i][1],idx);
            }
        }

        return nums;
    }
}