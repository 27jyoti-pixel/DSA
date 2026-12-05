class Solution {
    public String resultingString(String s) {
        char[] c = s.toCharArray();
        Stack<Character> st = new Stack<>();
        for(int i=0;i<c.length;i++){
            if(!st.isEmpty()){
                if(Math.abs(st.peek()-c[i])%26!=1 && Math.abs(st.peek()-c[i])%26!=25){
                    st.push(c[i]);
                }else{
                    if(!st.isEmpty()) st.pop();
                }
            }
            else st.push(c[i]);
        }


        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}