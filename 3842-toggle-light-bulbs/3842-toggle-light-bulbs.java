class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> on = new ArrayList<>();

        for(int i=0;i<bulbs.size();i++){
            if(!on.contains(bulbs.get(i))){
                on.add(bulbs.get(i));
            }else{
                on.remove(Integer.valueOf(bulbs.get(i)));
            }
        }

        Collections.sort(on);
        return on;
    }
}