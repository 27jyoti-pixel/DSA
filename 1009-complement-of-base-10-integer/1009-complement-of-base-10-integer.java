class Solution {
    public int bitwiseComplement(int n) {
        StringBuilder sb = new StringBuilder();
        String num = Integer.toBinaryString(n);
        for(int i=0;i<num.length();i++){
            if(num.charAt(i)=='0') sb.append('1');
            else sb.append('0');
        }
        return Integer.parseInt(sb.toString(),2);
    }
}