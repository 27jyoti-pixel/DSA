class Solution {
    public boolean canAliceWin(int n) {
        if(n<10) return false;
        int prev = 10;
        n-=prev;
        prev--;
        int i = 1;
    
        while(i<=51){
            if(i%2!=0){
                if(n-prev<0){
                    return true;
                }else{
                    n-=prev;
                    System.out.println("bob : "+n);
                    prev--;
                }
            }else{
                if(n-prev<0){
                    return false;
                }else{
                    n-=prev;
                    System.out.println("alice : "+n);
                    prev--;
                }
            }
            i++;
        }

        return true;
    }
}