class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String[] temp = new String[words.length];
        int j = 0 , i = 0;
        for(String t : words){
            if(j<temp.length && i+t.length()<=s.length()){
                temp[j++] = s.substring(i,i+t.length());
                i+=t.length();
            }
        }

        int k = 0 , l = 0 ;

        for(String o : temp){
            System.out.println(o);
        }

        int len = 0;
        while(k<temp.length){
            if(temp[k]==null) return false;
            len+=temp[k].length();
            if(!temp[k].equals(words[l])) return false;
            if(len==s.length()) return true;
            k++;
            l++;
        }

        return false;
    }
}