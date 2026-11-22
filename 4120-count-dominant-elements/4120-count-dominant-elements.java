class Solution {
    public int countDominantElements(int[] nums) {
        if(nums.length==1) return 1;
        List<Double> ngb = new ArrayList<>();

        for(int i=0;i<nums.length;i++){
            if(i==0) ngb.add(nums[1]*1.0);

            if(i==nums.length-1) ngb.add(nums[nums.length-2]*1.0);

            if(i-1>=0 && i+1<nums.length){
                ngb.add((nums[i-1]+nums[i+1])/2.0);
            }
        }

        int count = 0;   

        for(int i=0;i<nums.length;i++){
            if(nums[i]>=ngb.get(i)) count++;
        }

        return count;
    }
}