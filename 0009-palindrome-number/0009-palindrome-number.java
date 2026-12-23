class Solution {
    public boolean isPalindrome(int x) {
        if(x<0) return false;
        String n = String.valueOf(x);
        StringBuilder sb = new StringBuilder(n);
        sb = sb.reverse();
        return sb.toString().equals(n);
    }
}