class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();

        StringBuilder x = new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='A' && s.charAt(i)<='Z'){
                x.append((char)(s.charAt(i)-'A'+'a'));
            }else{
                x.append(s.charAt(i));
            }
        }

        helper(ans,x.toString(),0,new StringBuilder());
        return ans;
    }

    public void helper(List<String> ans,String s,int i,StringBuilder sb){
        if(i>=s.length()){
            ans.add(sb.toString());
            return;
        }

        if(!(s.charAt(i)>='a' && s.charAt(i)<='z')){
            sb.append(s.charAt(i));
            helper(ans,s,i+1,sb);
            sb.deleteCharAt(sb.length()-1);
        }else{
            int len = sb.length();
            sb.append(s.charAt(i));
            helper(ans,s,i+1,sb);
            sb.deleteCharAt(sb.length()-1);
            sb.append((char)(s.charAt(i)-'a'+'A'));
            helper(ans,s,i+1,sb);
            sb.deleteCharAt(sb.length()-1);
        }

    }
}