class Solution {
    public boolean areNumbersAscending(String s) {
        List<Integer> l = new ArrayList<>();
        String[] p = s.split(" ");

        for(int i=0;i<p.length;i++){
            if(Character.isDigit(p[i].charAt(0))){
                int x = Integer.parseInt(p[i]);
                l.add(x);
            } 
        }

        for(int i=0;i<l.size()-1;i++){
            if(l.get(i)>=l.get(i+1)) return false;
        }
        return true;
    }
}