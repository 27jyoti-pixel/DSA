class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        helper(ans,n,n,new StringBuilder());
        return ans;
    }

    public void helper(List<String> ans,int open,int close,StringBuilder sb){
        if(open==0 && close==0){
            ans.add(sb.toString());
            return;
        }

        else if(open==0 && close>0){
            sb.append(")");
            close--;
            helper(ans,open,close,sb);
            sb.deleteCharAt(sb.length()-1);
        }

        else if(open==close){
            sb.append("(");
            open--;
            helper(ans,open,close,sb);
            sb.deleteCharAt(sb.length()-1);
        }

        else if(open<close){
            sb.append("(");
            int x = open;
            open--;
            helper(ans,open,close,sb);
            sb.deleteCharAt(sb.length()-1);
            sb.append(")");
            close--;
            helper(ans,x,close,sb);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}