class Solution {
    public int minDeletion(String s, int k) {
        int count = 0;
        TreeMap<Character,Integer> mp = new TreeMap<>();
        for(int i=0;i<s.length();i++){
            mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
        }

        if(mp.size()<=k) return 0;
        int c = 0;

        List<Character> l = new ArrayList<>();

        for(Map.Entry<Character,Integer> e : mp.entrySet()){
            l.add(e.getKey());
        }

        Collections.sort(l,(a,b)->mp.getOrDefault(a,0)-mp.getOrDefault(b,0));
        System.out.println(l);
        int x = l.size()-k;

        for(int i=0;i<l.size();i++){
            if(x-->0){
                System.out.println(mp.get(l.get(i)));
                count+=mp.get(l.get(i));
            }
        }
        return count;
    }
}