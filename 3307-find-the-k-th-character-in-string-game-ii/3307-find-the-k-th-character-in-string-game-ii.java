class Solution {
    public char kthCharacter(long k, int[] operations) {
        long len = 1;
        int n = -1;
        while(len<k){
            len*=2;
            n++;
        }
        return helper(len,k,operations,n);
    }

    public char helper(long len,long k,int[] operations,int n){
        if(len==1) return 'a';
        if(operations[n]==0){
            if(k<=len/2){
                return helper(len/2,k,operations,n-1);
            }else{
                return helper(len/2,k-len/2,operations,n-1);
            }
        }else{
            if(k<=len/2){
                return helper(len/2,k,operations,n-1);
            }else{
                char ch = (char)((helper(len/2,k-len/2,operations,n-1)+1));
                ch = (char)('a'+(ch-'a')%26);
                return ch;
            }
        }
    }
}