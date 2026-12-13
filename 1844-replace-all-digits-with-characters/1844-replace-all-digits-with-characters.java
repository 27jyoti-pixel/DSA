class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(i%2==0) sb.append(c);
            else{
                int x = (int) s.charAt(i)-'0';
                sb.append((char)(x+s.charAt(i-1)));
            }
        }
        return sb.toString();
    }
}