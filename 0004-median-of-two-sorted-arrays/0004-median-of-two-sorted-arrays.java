class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length+nums2.length;
        int[] ans = new int[n];
        int i = 0;
        for(int j=0;j<nums1.length;j++){
            ans[i++] = nums1[j];
        }

        for(int k=0;k<nums2.length;k++){
            ans[i++] = nums2[k];
        }
        
        Arrays.sort(ans);
        double finalAns = 0;
        if(n%2!=0){
            finalAns = ans[ans.length/2];
        }else{
            int x = ans.length/2;
            int y = x-1;
            finalAns = (double)(ans[x]+ans[y])/2.0;
        }
        return finalAns;
    }
}