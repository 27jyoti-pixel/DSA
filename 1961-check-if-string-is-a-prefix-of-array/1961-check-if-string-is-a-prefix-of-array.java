class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j = 0;
        for(int i=0;i<words.length && j<s.length();i++){
            int x = words[i].length();
            if(s.length()<x+j) return false;
            
            if(!s.substring(j,x+j).equals(words[i])) return false;
            j+=x;
            
        }
        return j==s.length();
    }
}