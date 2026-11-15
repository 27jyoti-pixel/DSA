class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int count = 0;
        HashSet<Character> st = new HashSet<>();
        for(int i=0;i<allowed.length();i++){
            st.add(allowed.charAt(i));
        }

        for(String x : words){
            boolean pre = true;
            for(int i=0;i<x.length();i++){
                char c = x.charAt(i);
                if(!st.contains(c)){
                    pre = false;
                    break;
                }
            }
            if(pre) count++;
        }
        return count;
    }
}