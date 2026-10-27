class Solution {
    public String[] createGrid(int m, int n) {
        String[][] s = new String[m][n];
        if(m==1){
            for(int i=0;i<m;i++){
                for(int j=0;j<n;j++){
                    s[i][j]=".";
                }
            }
        }
        else{
            for(int i=0;i<m;i++){
                for(int j=0;j<n;j++){
                    if(j==0){
                        s[i][j]=".";
                    }else if(i==m-1){
                        s[i][j]=".";
                    }else{
                        s[i][j]="#";
                    }
                }
            }
        }

        String[] ans = new String[m];
        for(int i=0;i<m;i++){
            ans[i] = "";

            for(int j=0;j<n;j++){
                ans[i]+=s[i][j];
            }
        }
        
        return ans;
    }
}