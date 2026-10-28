class Solution {
    public int findComplement(int num) {
        StringBuilder sb = new StringBuilder();
        String n = Integer.toBinaryString(num);
        for(int i=0;i<n.length();i++){
            if(n.charAt(i)=='1') sb.append('0');
            else sb.append('1');
        }
        return Integer.parseInt(sb.toString(),2);
    }
}