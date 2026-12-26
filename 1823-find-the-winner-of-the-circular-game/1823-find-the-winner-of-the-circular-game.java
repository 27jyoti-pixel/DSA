class Solution {
    public int findTheWinner(int n, int k) {
        List<Integer> l = new ArrayList<>();
        for(int i=1;i<=n;i++){
            l.add(i);
        }
        helper(l,1,k,0);
        return l.get(0);
    }

    public void helper(List<Integer> l,int i,int k,int idx){
        if(l.size()==1) return;
        if(i==k){
            l.remove(idx);
            i=1;
            idx = idx%l.size();
        }else{
            i++;
            idx = (idx+1)%l.size();
        }
        helper(l,i,k,idx);
    }
}