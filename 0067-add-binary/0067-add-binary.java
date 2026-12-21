class Solution {
    public String addBinary(String a, String b) {
        int n = a.length()-1 , m = b.length()-1;

        StringBuilder ans = new StringBuilder();
        int carry = 0;
        while(n>=0 && m>=0){
            int sum = a.charAt(n)-'0'+b.charAt(m)-'0'+carry;
            if(sum==2){
                carry = 1;
                ans.append('0');
            }

            else if(sum==3){
                carry = 1;
                ans.append('1');
            }

            else{
                ans.append(sum);
                carry = sum/10;
            }
            n--;
            m--;
        }   

        while(n>=0){
            int sum = a.charAt(n)-'0'+carry;
            if(sum==2){
                carry = 1;
                ans.append('0');
            }

            else if(sum==3){
                carry = 1;
                ans.append('1');
            }
            
            else{
                ans.append(sum);
                carry = sum/10;
            }
            n--;
        }

        while(m>=0){
            int sum = b.charAt(m)-'0'+carry;
            if(sum==2){
                carry = 1;
                ans.append('0');
            }

            else if(sum==3){
                carry = 1;
                ans.append('1');
            }

            else{
                ans.append(sum);
                carry = sum/10;
            }
            m--;
        }

        if(carry!=0) ans.append(carry);
        ans = ans.reverse();
        System.out.println(ans);
        return ans.toString();
    }
}