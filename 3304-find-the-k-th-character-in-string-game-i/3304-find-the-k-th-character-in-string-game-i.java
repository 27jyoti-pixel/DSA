class Solution {
    public char kthCharacter(int k) {
        int len = 1;
        while(len<k){
            len*=2;
        }
        return helper(k,len);
    }

    public char helper(int k,int len){
        if(len==1) return 'a';
        if(k<=len/2) return helper(k,len/2);
        else return (char)(helper(k-len/2,len/2)+1);
    }
}