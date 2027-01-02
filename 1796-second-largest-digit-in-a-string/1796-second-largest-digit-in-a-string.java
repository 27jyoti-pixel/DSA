class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        TreeSet<Integer> st = new TreeSet<>();
        for(int i=0;i<n;i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                st.add(s.charAt(i)-'0');
            }
        }
        System.out.println(st);

        if(st.size()<=1) return -1;
        int sec = -1;
        int count = 0;


        for(int x : st){
            sec = x;
            count++;
            if(count==st.size()-1) break;
        }

        return sec;
    }
}