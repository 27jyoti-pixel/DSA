class Solution {
    public String reverseByType(String s) {
        char[] temp = new char[s.length()];

        List<Character> l = new ArrayList<>();
        List<Character> l2 = new ArrayList<>();

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='a' && s.charAt(i)<='z'){
                l.add(s.charAt(i));
            }else{
                l2.add(s.charAt(i));
            }
        }

        reverse(l);
        reverse(l2);

        int j = 0 , k = 0 , l3 = 0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='a' && s.charAt(i)<='z'){
                temp[j++] = l.get(l3++);
            }else{
                temp[j++] = l2.get(k++);
            }
        }

        StringBuilder ans = new StringBuilder();
        for(int i=0;i<temp.length;i++){
            ans.append(temp[i]);
        }

        return ans.toString();
    }

    public void reverse(List<Character> l){
        int i = 0 , j = l.size()-1;
        while(i<=j){
            char c = l.get(i);
            l.set(i,l.get(j));
            l.set(j,c);
            i++;
            j--;
        }
    }
}