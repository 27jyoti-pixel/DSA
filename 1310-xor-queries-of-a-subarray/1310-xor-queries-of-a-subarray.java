class Solution {
    public int[] xorQueries(int[] arr, int[][] queries) {
    int[] ans = new int[queries.length];
    int[] temp = new int[arr.length];

    temp[0] = arr[0];

    for(int i=1;i<arr.length;i++){
        temp[i] = temp[i-1]^arr[i];
    }

    int k = 0;
    for(int i=0;i<queries.length;i++){
        int x = queries[i][1];
        int y = queries[i][0]-1;
        if(y>=0){
            ans[k++] = temp[x]^temp[y];
        }else{
            ans[k++] = temp[x];
        }
    }

    return ans;   
    }
}