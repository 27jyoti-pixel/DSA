class Solution {
    public int kthGrammar(int n, int k) {
        return helper(n,k);
    }

    public int helper(int n,int k){
        if(n==1 && k==1) return 0;
        if(k<=((int)Math.pow(2,n-1))/2) return helper(n-1,k);
        else return 1-helper(n-1,k-((int)Math.pow(2,n-1))/2);
    }
}