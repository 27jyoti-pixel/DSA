class Solution {

    public int rev(int n){
        int r = 0;
        while(n>0){
            r = r*10+(n%10);
            n/=10;
        }

        String x = String.valueOf(r);
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<x.length();i++){
            if(x.charAt(i)!=0) sb.append(x.charAt(i));
        }
        
        return Integer.parseInt(sb.toString());
    }

    public int findMirrorException(int[] nums) {
        // if(nums.length==1) return -1;
        HashSet<Integer> st = new HashSet<>();
        for(int x : nums){
            st.add(x);
        }

        HashMap<Integer,Integer> mp = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mp.put(rev(nums[i]),nums[i]);
        }

        for(Map.Entry<Integer,Integer> e : mp.entrySet()){
            if(!st.contains(e.getKey())) return e.getValue();
        }
        return -1;
    }
}