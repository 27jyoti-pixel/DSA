class Solution {
    public String reverseWords(String s) {
        s=s.trim();
        String[] p =s.split("\\s+");
        int n = p.length;

        int i=0,j=n-1;
        while(i<j){
            String x = p[i];
            p[i] = p[j];
            p[j] = x;
            i++;
            j--;
        }

        String ans = "";
        for(int k=0;k<p.length;k++){
            ans+=(p[k] +" ");
        }

        ans  = ans.trim();
        return ans;
    }
}