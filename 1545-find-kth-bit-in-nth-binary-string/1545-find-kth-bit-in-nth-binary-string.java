class Solution {
    public char findKthBit(int n, int k) {
        // if(k==1) return '0';
        return helper(n,k);
    }

    public char helper(int n,int k){
        if(k==1) return '0';
        if(k==(int)(Math.pow(2,n-1))) return '1';
        else if(k<(int)(Math.pow(2,n-1))) return helper(n-1,k);
        else {
            if(helper(n-1,(int)(Math.pow(2,n))-k)=='0'){
                return '1';
            }else{
                return '0';
            }
        }
    }
}