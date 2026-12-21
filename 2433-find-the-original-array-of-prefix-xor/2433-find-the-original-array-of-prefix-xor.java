class Solution {
    public int[] findArray(int[] pref) {
        int[] ans = new int[pref.length];
        if(pref.length==1){
            ans[0] = pref[0];
            return ans;
        }
        ans[0] = pref[0];   
        ans[1] = pref[0]^pref[1];

        for(int i=2;i<pref.length;i++){
            ans[i] = pref[i]^pref[i-1];
        }

        return ans;
    }
}