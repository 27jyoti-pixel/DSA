class Solution {
    public int minFlips(int a, int b, int c) {
        int count = 0;
        while(a!=0 || b!=0 || c!=0){
            int x = a&1 , y = b&1 , z = c&1;
            if(z==0){
                if(x==1 && y==1) count+=2;
                else if(x==1 && y==0) count+=1;
                else if(x==0 && y==1) count+=1;
            }else{
                if(x==0 && y==0) count+=1;
            }

            a = a>>1;
            b = b>>1;
            c = c>>1;
        }

        return count;
    }
}