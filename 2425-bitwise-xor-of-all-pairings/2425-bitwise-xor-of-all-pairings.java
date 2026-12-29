class Solution {
    public int xorAllNums(int[] nums1, int[] nums2) {
        if(nums1.length%2==0 && nums2.length%2==0) return 0;
        if(nums1.length%2==0 && nums2.length%2!=0){
            int ans = 0;
            for(int x : nums1){
                ans^=x;
            }
            return ans;
        }

        else if(nums2.length%2==0 && nums1.length%2!=0){
            int ans = 0;
            for(int x : nums2){
                ans^=x;
            }
            return ans;
        }

        int ans = 0;
        for(int x : nums1){
            ans^=x;
        }

        for(int x : nums2){
            ans^=x;
        }

        return ans;
    }
}