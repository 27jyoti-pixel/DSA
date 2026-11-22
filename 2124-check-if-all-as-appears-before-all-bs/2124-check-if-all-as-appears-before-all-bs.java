class Solution {
    public boolean checkString(String s) {
        int n = s.length();
        HashMap<Character,Integer> mp = new HashMap<>();
        for(int i=0;i<n;i++){
            mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
        }

        if(!mp.containsKey('a')) return true;
        int count = mp.get('a');
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='a') count--;
            if(s.charAt(i)=='b' && count!=0) return false;
        }

        return true;
    }
}