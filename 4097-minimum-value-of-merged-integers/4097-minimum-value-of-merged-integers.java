class Solution {
    public int minMergedInteger(int[] nums) {
        int min = Integer.MAX_VALUE;
        List<Integer> l = new ArrayList<>();
        for(int i=0;i<nums.length-1;i++){
            StringBuilder sb = new StringBuilder();
            sb.append(String.valueOf(nums[i]));
            sb.append(String.valueOf(nums[i+1]));
            l.add(Integer.parseInt(sb.toString()));
            i++;
        }

        System.out.println(l);
        for(int x : l){
            min = Math.min(min,x);
        }
        return min;
    }
}