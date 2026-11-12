class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int len = 1;
        int n = nums.length;
        List<List<Integer>> a = new ArrayList<>();

        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                List<Integer> x = new ArrayList<>();
                boolean inc = true;
                for(int k=i;k<=j;k++){
                    if(k+1<=j && nums[k]>=nums[k+1]){
                        inc = false;
                        break;
                    }
                    x.add(nums[k]);
                }
                if(inc){
                    a.add(x);
                }
            }

            for(int j=i;j<n;j++){
                List<Integer> x = new ArrayList<>();
                boolean dec = true;
                for(int k=i;k<=j;k++){
                    if(k+1<=j && nums[k]<=nums[k+1]){
                        dec = false;
                        break;
                    }
                    x.add(nums[k]);
                }
                if(dec){
                    a.add(x);
                }
            }
        }

        for(List<Integer> x : a){
            len = Math.max(len,x.size());
        }

        return len;
    }
}