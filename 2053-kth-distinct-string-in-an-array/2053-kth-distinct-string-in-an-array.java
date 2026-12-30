class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> mp = new LinkedHashMap<>();
        for(int i=0;i<arr.length;i++){
            mp.put(arr[i],mp.getOrDefault(arr[i],0)+1);
        }

        List<String> l = new ArrayList<>();
        for(Map.Entry<String,Integer> e : mp.entrySet()){
            if(e.getValue()==1){
                l.add(e.getKey());
            }
        }

        return k>l.size()? "" : l.get(k-1);
    }
}